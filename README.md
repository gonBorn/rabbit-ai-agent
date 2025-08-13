# AI File System Agent

This is a command-line AI agent that can read and write files on your local file system. It uses an AI model to interpret natural language commands and translate them into file operations.

## Setup

1.  **Create a `.env` file** in the root of the project. This file will store your configuration.

2.  **Add the following environment variables** to the `.env` file:

    ```
    API_KEY=your_api_key_here
    FILE_PATH=/path/to/your/files
    OPENAI_BASE_URL=https://your.api.endpoint.net
    ```

    -   `API_KEY`: Your API key for the AI model provider.
    -   `FILE_PATH`: The absolute path to the directory where the agent will read and write files. The agent will create this directory if it doesn't exist.
    -   `OPENAI_BASE_URL`: The base URL for the AI model's API endpoint.

## Build

To build the project, run the following command:

```bash
./gradlew ktlintFormat
```

```bash
./gradlew build
```

## Usage

The agent runs as a web server, exposing an API for interacting with the file system.

1.  **Run the application:**
    ```bash
    ./gradlew run
    ```
    The server will start on port 8080.

2.  **Send requests to the API:**
    You can interact with the agent by sending POST requests to the `/chat` endpoint.

    **Example using `curl`:**

    To write a file:
    ```bash
    curl -X POST http://localhost:8080/chat \
         -H "Content-Type: application/json" \
         -d '{"prompt": "write a file named '\''greeting.txt'\'' with the content '\''Hello from the AI agent!'\''"}'
    ```

    To read a file:
    ```bash
    curl -X POST http://localhost:8080/chat \
         -H "Content-Type: application/json" \
         -d '{"prompt": "read the file named '\''greeting.txt'\''"}'
    ```

    The server will respond with a JSON object containing the output of the operation.


## Model

This agent is configured to use the `claude-sonnet-4-20250514` model.
