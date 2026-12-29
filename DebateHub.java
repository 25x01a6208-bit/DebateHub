import java.util.*;
import java.util.regex.*;

/**
 * Debate Hub - Virtual Debate and Discussion Platform
 * College PBL Project | Domain: Java Programming
 * Student: B. Abhishek
 * College: Narsimha Reddy Engineering College
 * Department: CSE - Cyber Security
 */
public class DebateHub {

    enum Team {
        FOR, AGAINST
    }

    static class Participant {
        final String id;
        final String name;
        final String department;

        Participant(String id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        @Override
        public String toString() {
            return name + " (" + department + ") [" + id + "]";
        }
    }

    static class ArgumentPost {
        final int id;
        final String authorId;
        final String authorName;
        final Team team;
        final String content;
        final Set<String> voterIds = new HashSet<>();

        ArgumentPost(int id, String authorId, String authorName, Team team, String content) {
            this.id = id;
            this.authorId = authorId;
            this.authorName = authorName;
            this.team = team;
            this.content = content;
        }

        int getVotes() {
            return voterIds.size();
        }
    }

    static class DebateTopic {
        final int id;
        final String title;
        final String category;
        final String createdBy;
        final Map<String, Team> teamMembers = new LinkedHashMap<>();
        final List<ArgumentPost> arguments = new ArrayList<>();

        DebateTopic(int id, String title, String category, String createdBy) {
            this.id = id;
            this.title = title;
            this.category = category;
            this.createdBy = createdBy;
        }

        int getVotesFor(Team team) {
            int total = 0;
            for (ArgumentPost post : arguments) {
                if (post.team == team) {
                    total += post.getVotes();
                }
            }
            return total;
        }
    }

    private static final Set<String> ABUSIVE_WORDS = new HashSet<>(Arrays.asList(
            "idiot", "stupid", "dumb", "moron", "fool", "loser", "shut up",
            "trash", "hate", "abusive", "useless", "jerk", "bastard", "damn",
            "hell", "crap", "bullshit", "shit", "fuck", "asshole", "bitch",
            "scum", "pathetic", "clown", "nonsense"
    ));

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Map<String, Participant> PARTICIPANTS = new LinkedHashMap<>();
    private static final List<DebateTopic> TOPICS = new ArrayList<>();

    private static int nextParticipantId = 1;
    private static int nextTopicId = 1;
    private static int nextArgumentId = 1;
    private static int blockedLanguageCount = 0;
    private static int blockedSelfVoteCount = 0;
    private static int blockedDuplicateVoteCount = 0;

    private static Participant activeParticipant = null;

    public static void main(String[] args) {
        seedDemoData();
        System.out.println("==========================================================");
        System.out.println("  DEBATE HUB - Virtual Debate and Discussion Platform");
        System.out.println("  B. Abhishek | CSE - Cyber Security");
        System.out.println("  Narsimha Reddy Engineering College");
        System.out.println("==========================================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1":
                    registerParticipant();
                    break;
                case "2":
                    switchParticipant();
                    break;
                case "3":
                    createTopic();
                    break;
                case "4":
                    joinTeam();
                    break;
                case "5":
                    postArgument();
                    break;
                case "6":
                    voteArgument();
                    break;
                case "7":
                    displayDiscussionAndResults();
                    break;
                case "8":
                    displaySecuritySummary();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using Debate Hub. Exiting...");
                    break;
                default:
                    System.out.println("[!] Invalid option. Please enter a number from 0 to 8.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Active Participant: " + (activeParticipant == null ? "None" : activeParticipant));
        System.out.println("----------------------------------------------------------");
        System.out.println("1. Register Participant");
        System.out.println("2. Switch Active Participant");
        System.out.println("3. Create Debate Topic");
        System.out.println("4. Join FOR / AGAINST Team");
        System.out.println("5. Post Argument (Abusive Language Filtered)");
        System.out.println("6. Vote on Argument (Self & Duplicate Vote Protected)");
        System.out.println("7. Display Discussion and Voting Results");
        System.out.println("8. View Moderation & Security Log Summary");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void seedDemoData() {
        Participant abhishek = new Participant("P" + nextParticipantId++, "B. Abhishek", "CSE - Cyber Security");
        Participant ananya = new Participant("P" + nextParticipantId++, "Ananya Reddy", "CSE - Cyber Security");
        Participant karthik = new Participant("P" + nextParticipantId++, "Karthik Rao", "CSE - AI & ML");
        PARTICIPANTS.put(abhishek.id, abhishek);
        PARTICIPANTS.put(ananya.id, ananya);
        PARTICIPANTS.put(karthik.id, karthik);
        activeParticipant = abhishek;

        DebateTopic topic = new DebateTopic(
                nextTopicId++,
                "Should AI Tools Be Allowed During Engineering Exams?",
                "Education & Tech",
                abhishek.name
        );
        topic.teamMembers.put(abhishek.id, Team.FOR);
        topic.teamMembers.put(ananya.id, Team.AGAINST);
        topic.teamMembers.put(karthik.id, Team.FOR);

        ArgumentPost a1 = new ArgumentPost(
                nextArgumentId++, abhishek.id, abhishek.name, Team.FOR,
                "Allowing AI in open-problem exams mirrors real engineering workflows and tests critical thinking."
        );
        a1.voterIds.add(karthik.id);

        ArgumentPost a2 = new ArgumentPost(
                nextArgumentId++, ananya.id, ananya.name, Team.AGAINST,
                "Foundational debugging and security reasoning skills must be mastered independently before relying on AI."
        );
        a2.voterIds.add(abhishek.id);

        topic.arguments.add(a1);
        topic.arguments.add(a2);
        TOPICS.add(topic);
    }

    private static void registerParticipant() {
        System.out.print("Enter participant name: ");
        String name = SCANNER.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("[!] Name cannot be empty.");
            return;
        }
        System.out.print("Enter department (default: CSE - Cyber Security): ");
        String dept = SCANNER.nextLine().trim();
        if (dept.isEmpty()) {
            dept = "CSE - Cyber Security";
        }
        for (Participant p : PARTICIPANTS.values()) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.println("[!] A participant with that name is already registered: " + p);
                return;
            }
        }
        String id = "P" + nextParticipantId++;
        Participant p = new Participant(id, name, dept);
        PARTICIPANTS.put(id, p);
        activeParticipant = p;
        System.out.println("[OK] Registered and switched to: " + p);
    }

    private static void switchParticipant() {
        if (PARTICIPANTS.isEmpty()) {
            System.out.println("[!] No participants registered yet.");
            return;
        }
        System.out.println("Registered Participants:");
        for (Participant p : PARTICIPANTS.values()) {
            System.out.println("  " + p);
        }
        System.out.print("Enter Participant ID (e.g., P1): ");
        String id = SCANNER.nextLine().trim().toUpperCase();
        Participant selected = PARTICIPANTS.get(id);
        if (selected == null) {
            System.out.println("[!] Participant ID not found.");
            return;
        }
        activeParticipant = selected;
        System.out.println("[OK] Active participant changed to: " + activeParticipant);
    }

    private static void createTopic() {
        if (!requireActiveParticipant()) return;
        System.out.print("Enter debate topic title: ");
        String title = SCANNER.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("[!] Topic title cannot be empty.");
            return;
        }
        if (containsAbusiveLanguage(title)) {
            blockedLanguageCount++;
            System.out.println("[BLOCKED] Topic rejected: abusive language detected.");
            return;
        }
        System.out.print("Enter category (e.g., Cyber Security, Education): ");
        String category = SCANNER.nextLine().trim();
        if (category.isEmpty()) {
            category = "General";
        }
        DebateTopic topic = new DebateTopic(nextTopicId++, title, category, activeParticipant.name);
        TOPICS.add(topic);
        System.out.println("[OK] Created Topic #" + topic.id + ": " + topic.title);
    }

    private static void joinTeam() {
        if (!requireActiveParticipant()) return;
        DebateTopic topic = selectTopic();
        if (topic == null) return;

        System.out.print("Choose team (1 = FOR, 2 = AGAINST): ");
        String teamChoice = SCANNER.nextLine().trim();
        Team team;
        if ("1".equals(teamChoice) || "FOR".equalsIgnoreCase(teamChoice)) {
            team = Team.FOR;
        } else if ("2".equals(teamChoice) || "AGAINST".equalsIgnoreCase(teamChoice)) {
            team = Team.AGAINST;
        } else {
            System.out.println("[!] Invalid team selection.");
            return;
        }

        topic.teamMembers.put(activeParticipant.id, team);
        System.out.println("[OK] " + activeParticipant.name + " joined Team " + team + " for Topic #" + topic.id);
    }

    private static void postArgument() {
        if (!requireActiveParticipant()) return;
        DebateTopic topic = selectTopic();
        if (topic == null) return;

        Team team = topic.teamMembers.get(activeParticipant.id);
        if (team == null) {
            System.out.println("[!] Join FOR or AGAINST team for this topic before posting.");
            return;
        }

        System.out.print("Enter your argument for Team " + team + ": ");
        String content = SCANNER.nextLine().trim();
        if (content.isEmpty()) {
            System.out.println("[!] Argument cannot be empty.");
            return;
        }
        if (containsAbusiveLanguage(content)) {
            blockedLanguageCount++;
            System.out.println("[BLOCKED] Argument rejected by abusive language filter.");
            return;
        }

        ArgumentPost post = new ArgumentPost(
                nextArgumentId++, activeParticipant.id, activeParticipant.name, team, content
        );
        topic.arguments.add(post);
        System.out.println("[OK] Argument #" + post.id + " posted under Team " + team + ".");
    }

    private static void voteArgument() {
        if (!requireActiveParticipant()) return;
        DebateTopic topic = selectTopic();
        if (topic == null) return;

        if (topic.arguments.isEmpty()) {
            System.out.println("[!] No arguments posted for this topic yet.");
            return;
        }

        System.out.println("Arguments in Topic #" + topic.id + ":");
        for (ArgumentPost post : topic.arguments) {
            System.out.printf("  #%d [%s] %s: %s (Votes: %d)%n",
                    post.id, post.team, post.authorName, post.content, post.getVotes());
        }

        System.out.print("Enter Argument ID to vote for: ");
        int argId;
        try {
            argId = Integer.parseInt(SCANNER.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid argument ID.");
            return;
        }

        ArgumentPost target = null;
        for (ArgumentPost post : topic.arguments) {
            if (post.id == argId) {
                target = post;
                break;
            }
        }
        if (target == null) {
            System.out.println("[!] Argument ID not found.");
            return;
        }

        if (target.authorId.equals(activeParticipant.id)) {
            blockedSelfVoteCount++;
            System.out.println("[BLOCKED] Self-voting is not allowed!");
            return;
        }
        if (target.voterIds.contains(activeParticipant.id)) {
            blockedDuplicateVoteCount++;
            System.out.println("[BLOCKED] Duplicate voting is not allowed! You already voted for this argument.");
            return;
        }

        target.voterIds.add(activeParticipant.id);
        System.out.println("[OK] Vote recorded! Total votes for Argument #" + target.id + ": " + target.getVotes());
    }

    private static void displayDiscussionAndResults() {
        if (TOPICS.isEmpty()) {
            System.out.println("[!] No debate topics available.");
            return;
        }
        for (DebateTopic topic : TOPICS) {
            System.out.println();
            System.out.println("==========================================================");
            System.out.println("Topic #" + topic.id + " [" + topic.category + "]: " + topic.title);
            System.out.println("Created by: " + topic.createdBy + " | Team Members: " + topic.teamMembers.size());
            System.out.println("----------------------------------------------------------");

            int forVotes = topic.getVotesFor(Team.FOR);
            int againstVotes = topic.getVotesFor(Team.AGAINST);

            System.out.println("TEAM FOR (" + forVotes + " votes):");
            for (ArgumentPost post : topic.arguments) {
                if (post.team == Team.FOR) {
                    System.out.printf("  #%d %s: %s [%d votes]%n",
                            post.id, post.authorName, post.content, post.getVotes());
                }
            }

            System.out.println("TEAM AGAINST (" + againstVotes + " votes):");
            for (ArgumentPost post : topic.arguments) {
                if (post.team == Team.AGAINST) {
                    System.out.printf("  #%d %s: %s [%d votes]%n",
                            post.id, post.authorName, post.content, post.getVotes());
                }
            }

            String winner = forVotes == againstVotes ? "TIE" : (forVotes > againstVotes ? "TEAM FOR" : "TEAM AGAINST");
            System.out.println("----------------------------------------------------------");
            System.out.println("Current Leading Result: " + winner + " (FOR: " + forVotes + " | AGAINST: " + againstVotes + ")");
        }
    }

    private static void displaySecuritySummary() {
        System.out.println();
        System.out.println("=== Moderation & Security Summary ===");
        System.out.println("Abusive Language Posts Blocked : " + blockedLanguageCount);
        System.out.println("Self-Vote Attempts Blocked     : " + blockedSelfVoteCount);
        System.out.println("Duplicate Vote Attempts Blocked: " + blockedDuplicateVoteCount);
    }

    private static boolean requireActiveParticipant() {
        if (activeParticipant == null) {
            System.out.println("[!] Please register or select a participant first.");
            return false;
        }
        return true;
    }

    private static DebateTopic selectTopic() {
        if (TOPICS.isEmpty()) {
            System.out.println("[!] No debate topics available. Create one first.");
            return null;
        }
        System.out.println("Available Topics:");
        for (DebateTopic t : TOPICS) {
            System.out.println("  #" + t.id + " [" + t.category + "] " + t.title);
        }
        System.out.print("Enter Topic ID: ");
        int id;
        try {
            id = Integer.parseInt(SCANNER.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[!] Invalid topic ID.");
            return null;
        }
        for (DebateTopic t : TOPICS) {
            if (t.id == id) {
                return t;
            }
        }
        System.out.println("[!] Topic ID not found.");
        return null;
    }

    public static boolean containsAbusiveLanguage(String text) {
        String normalized = text.toLowerCase(Locale.ROOT)
                .replace('0', 'o')
                .replace('1', 'i')
                .replace('3', 'e')
                .replace('4', 'a')
                .replace('@', 'a')
                .replace('$', 's')
                .replace('5', 's')
                .replaceAll("[^a-z\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        for (String term : ABUSIVE_WORDS) {
            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(term) + "\\b");
            if (pattern.matcher(normalized).find()) {
                return true;
            }
        }
        return false;
    }
}
