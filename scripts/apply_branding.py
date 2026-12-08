#!/usr/bin/env python3
"""Apply NEXORA display-name and settings-footer branding to upstream source."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[2] / "source"
RES = ROOT / "TMessagesProj" / "src" / "main" / "res"
SETTINGS = ROOT / "TMessagesProj" / "src" / "main" / "java" / "org" / "telegram" / "ui" / "SettingsActivity.java"

if not RES.is_dir() or not SETTINGS.is_file():
    sys.exit("Expected Telegram Android source was not found; refusing to patch an unknown tree.")

changed = []
for file in RES.glob("values*/strings.xml"):
    original = file.read_text(encoding="utf-8")
    updated = original
    replacements = (
        (r'(<string\s+name="AppName"[^>]*>).*?(</string>)', r'\1NEXORA MESSENGER\2'),
        (r'(<string\s+name="AppNameBeta"[^>]*>).*?(</string>)', r'\1NEXORA BETA\2'),
        (r'(<string\s+name="TelegramVersion"[^>]*>).*?(</string>)', r'\1NEXORA MESSENGER %1$s\2'),
    )
    for pattern, replacement in replacements:
        updated = re.sub(pattern, replacement, updated, count=1, flags=re.S)
    if updated != original:
        file.write_text(updated, encoding="utf-8")
        changed.append(str(file.relative_to(ROOT)))

text = SETTINGS.read_text(encoding="utf-8")
old = "versionView.setText(getVersionName());"
new = 'versionView.setText(getVersionName() + "\\nNEXORA MESSENGER\\nDeveloper: Shayan Ramezani");'
if new not in text:
    if old not in text:
        sys.exit("SettingsActivity version label pattern changed; refusing to guess.")
    SETTINGS.write_text(text.replace(old, new, 1), encoding="utf-8")
    changed.append(str(SETTINGS.relative_to(ROOT)))

print("NEXORA branding already present." if not changed else "Updated: " + ", ".join(changed))
