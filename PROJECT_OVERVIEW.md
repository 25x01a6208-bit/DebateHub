# Project Documentation Overview

## Project Information
- **Title:** Debate Hub – Virtual Debate and Discussion Platform
- **Domain:** Java Programming
- **Student:** B. Abhishek
- **College:** Narsimha Reddy Engineering College
- **Department:** CSE – Cyber Security

## Core Modules
1. **Participant Management:** Registration and active participant switching with unique participant IDs.
2. **Topic Management:** Create categorized debate topics and track participation.
3. **Team Assignment:** Join either the `FOR` or `AGAINST` team per topic.
4. **Discussion Engine:** Post structured arguments linked to participant identity and team stance.
5. **Security & Moderation Layer:**
   - Abusive language detection with leetspeak/punctuation normalization and word-boundary matching.
   - Self-voting prevention (`authorId != voterId`).
   - Duplicate voting prevention (unique `(voterId, argumentId)` tracking).
   - Real-time security event counter / moderation audit log.
6. **Results & Analytics:** Live `FOR` vs `AGAINST` vote tally, percentage share bar, and leading team status.

## Suggested PBL Viva Demonstration Flow
1. Register a new participant (e.g., your examiner's name or a classmate).
2. Create a new debate topic.
3. Join the `FOR` team and post a valid argument.
4. Try posting an argument with an abusive word to demonstrate the **moderation filter**.
5. Try voting on your own argument to demonstrate **self-voting prevention**.
6. Switch to another participant, vote once (accepted), then click Vote again to demonstrate **duplicate voting prevention**.
7. View the updated **Results** tab and **Security Shield** counters.
