#!/usr/bin/env python3
"""Copies the sources of Objenesis into modjenesis.

usage: python3 -I scripts/copy-objenesis.py <checkout of Objenesis> && ./gradlew spotlessApply

What this script changes is what the file NOTICE says was changed: the package, the header of each
file and the name of the module in a message. src/main/java/module-info.java is modjenesis' own and
is left alone. The tests are not copied, since they hold tests of modjenesis' own; compare them by
hand.
"""
import pathlib
import re
import sys

TARGET = pathlib.Path(__file__).resolve().parent.parent / "src/main/java/io/github/astrapi69/modjenesis"

# These only forward to the library objenesis-exotic. Its classes implement the interfaces of
# Objenesis, not the ones of modjenesis, so there is nothing they could forward to
LEFT_OUT = {
    "instantiator/basic/DelegatingToExoticInstantiator.java",
    "instantiator/basic/ProxyingInstantiator.java",
    "instantiator/sun/MagicInstantiator.java",
}

END_OF_LICENSE = " * limitations under the License.\n */\n"
END_OF_LICENSE_CHANGED = (
    " * limitations under the License.\n"
    " *\n"
    " * This file is a modified copy of the one in Objenesis, https://github.com/easymock/objenesis.\n"
    " * Asterios Raptis changed it for modjenesis; the file NOTICE names the changes.\n"
    " */\n"
)


def of_modjenesis(text: str) -> str:
    if END_OF_LICENSE not in text:
        raise ValueError("the header is not the one of the Apache License")
    text = text.replace(END_OF_LICENSE, END_OF_LICENSE_CHANGED, 1)
    text = text.replace("=org.objenesis\"", "=modjenesis.main\"")
    # EmptyClass is an example in the Javadoc of ClassUtils, not a class
    return re.sub(r"org\.objenesis\b(?!\.EmptyClass)", "io.github.astrapi69.modjenesis", text)


def main(checkout: str) -> None:
    source = pathlib.Path(checkout) / "main/src/main/java/org/objenesis"
    names = {file.relative_to(source).as_posix() for file in source.rglob("*.java")}
    if not names:
        raise SystemExit(f"no sources in {source}")
    copies = {
        name: of_modjenesis((source / name).read_text(encoding="utf-8"))
        for name in sorted(names - LEFT_OUT)
    }
    gone = {file.relative_to(TARGET).as_posix() for file in TARGET.rglob("*.java")} - copies.keys()
    for name, text in copies.items():
        (TARGET / name).parent.mkdir(parents=True, exist_ok=True)
        (TARGET / name).write_text(text, encoding="utf-8")
    for name in sorted(gone):
        (TARGET / name).unlink()
    print(f"{len(copies)} files copied, {len(names & LEFT_OUT)} left out, {len(gone)} removed here")


if __name__ == "__main__":
    if len(sys.argv) != 2:
        raise SystemExit(__doc__)
    main(sys.argv[1])
