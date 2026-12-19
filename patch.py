
from pathlib import Path

ROOT = Path("src/main/java/com/oresgivesop")

TARGET_DIRS = [
    ROOT / "entity",
    ROOT / "event",
]

REPLACEMENTS = {
    "MobEffects.MOVEMENT_SLOWDOWN": "MobEffects.SLOWNESS",
    "MobEffects.MOVEMENT_SPEED": "MobEffects.SPEED",
    "MobEffects.DIG_SPEED": "MobEffects.HASTE",
    "MobEffects.DIG_SLOWDOWN": "MobEffects.MINING_FATIGUE",
    "MobEffects.DAMAGE_BOOST": "MobEffects.STRENGTH",
    "MobEffects.DAMAGE_RESISTANCE": "MobEffects.RESISTANCE",
    "MobEffects.JUMP": "MobEffects.JUMP_BOOST",
    ".moveTo(": ".snapTo(",
}

total_changes = 0

for directory in TARGET_DIRS:
    if not directory.is_dir():
        print(f"SKIPPED: Directory not found: {directory}")
        continue

    for file_path in directory.rglob("*.java"):
        original = file_path.read_text(encoding="utf-8")
        updated = original
        file_changes = 0

        for old, new in REPLACEMENTS.items():
            count = updated.count(old)
            if count:
                updated = updated.replace(old, new)
                file_changes += count

        if file_changes:
            file_path.write_text(updated, encoding="utf-8")
            total_changes += file_changes
            print(f"UPDATED: {file_path} ({file_changes} replacements)")

print(f"\nFinished. Total replacements: {total_changes}")
