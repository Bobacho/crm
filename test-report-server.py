import os
import socketserver
from http.server import SimpleHTTPRequestHandler
from pathlib import Path

PORT = 8081

HANDLER = SimpleHTTPRequestHandler

with socketserver.TCPServer(("", PORT), HANDLER) as httpd:
    print(f"Serving at port {PORT}")
    current = os.getcwd()
    os.chdir(path=Path(current + "/build/reports/tests"))
    httpd.serve_forever()
