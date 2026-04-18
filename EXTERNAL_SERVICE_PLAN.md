# External Service Plan

## Motivational quote integration
StudyBuddy will use the free quotable.io API to fetch motivational quotes for the dashboard.

## Planned flow
1. Create a Retrofit client with the base URL https://api.quotable.io/
2. Call the random endpoint to load a motivational quote
3. Show the quote content and author on the dashboard when dashboard logic is added
4. Handle network errors with a simple fallback message
