# Rustudio Bridge

A static, mobile-friendly browser dashboard for attempting a direct connection to a Rustudio Streamable HTTP MCP endpoint.

## Deploy
Push to `main`; the GitHub Actions workflow publishes the contents of `rustudio-bridge/` to GitHub Pages. The Pages URL appears in the workflow deployment environment.

## Security
- No endpoint URL or token is committed to this repository.
- The endpoint is entered at runtime and held in page memory only.
- Do not paste secrets into issues, commits, screenshots, or public diagnostics.
- Rotate any access token that was previously exposed.

## Limitations
This static browser app requires Rustudio to permit browser CORS requests and support the MCP Streamable HTTP protocol used here. If CORS blocks requests, a trusted server-side proxy is required. This project does not connect the app to ChatGPT or bypass ChatGPT MCP availability restrictions.
