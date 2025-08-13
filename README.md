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
./gradlew build
```

## Usage

You can run the agent from the command line using `gradlew run`. The agent takes a natural language prompt as an argument.

### Write a file

To write a file, provide a prompt that includes the filename and the content.

**Example:**

```bash
./gradlew run --args="write a file named 'greeting.txt' with the content 'Hello from the AI agent!'"
```

The agent will generate and execute the command `write greeting.txt Hello from the AI agent!`, creating a file named `greeting.txt` in the directory specified by `FILE_PATH` with the given content.

### Read a file

To read a file, provide a prompt that includes the filename.

**Example:**

```bash
./gradlew run --args="read the file named 'greeting.txt'"
```

The agent will generate and execute the command `read greeting.txt` and print the contents of the file to the console.

## Model

This agent is configured to use the `claude-sonnet-4-20250514` model.
