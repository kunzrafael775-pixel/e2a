
import sys
import os

APP_NAME = "E2A"
APP_VERSION = "1.0"


def start_e2a():
    return {
        "name": APP_NAME,
        "version": APP_VERSION,
        "python": sys.version,
        "status": "running",
        "offline": True
    }


def get_status():
    return "E2A Python Engine läuft!"


def execute_python(code):
    namespace = {}

    try:
        exec(code, namespace)
        return "Code erfolgreich ausgeführt."
    except Exception as error:
        return f"Python-Fehler: {error}"


def get_storage():
    return os.environ.get("HOME", "")
  
