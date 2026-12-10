"""Verify the optional OBS Overlay integration in a packed BowAlert JAR."""
import json
import sys
import zipfile
from pathlib import Path

target = sys.argv[1]
[jar] = [file for file in Path("build/libs").glob(f"bow-alert-{target}-*.jar")
         if not file.name.endswith("-sources.jar")]

with zipfile.ZipFile(jar) as archive:
    names = set(archive.namelist())
    metadata = json.loads(archive.read("fabric.mod.json"))
    integration = "com/halfdrop/bowalert/ObsOverlayBridge.class"
    assert metadata["depends"]["minecraft"] == target
    assert "obs_overlay" not in metadata["depends"], "Overlay must remain optional"
    assert not any(name.startswith("me/zziger/obsoverlay/") for name in names)
    assert (integration in names) == (target == "26.4")
    if target == "26.4":
        for language in ("en_us", "zh_cn"):
            translations = json.loads(archive.read(f"assets/bowalert/lang/{language}.json"))
            for name in ("obs_overlay.component.bowalert.warning",
                         "obs_overlay.component.bowalert.warning.tooltip"):
                assert translations[name], f"Missing {name} in {language}"
print(f"Optional overlay packaging verified: {jar.name}")
