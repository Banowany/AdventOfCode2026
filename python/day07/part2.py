import re
from pathlib import Path

from sympy import Eq, linsolve, symbols


INPUT_PATH = (
    Path(__file__).resolve().parents[2]
    / "src"
    / "main"
    / "resources"
    / "day07"
    / "input.txt"
)

def createEquation(line: str, axis: str):
    name = r"[A-Za-z][A-Za-z0-9_]*"
    patterns = (
        (
            "absolute",
            re.compile(rf"(?P<name>{name})\s+is\s+at\s+(?P<x>[+-]?\d+)\s*,\s*(?P<y>[+-]?\d+)"),
        ),
        (
            "offset",
            re.compile(rf"(?P<name>{name})\s+is\s+(?P<dx>[+-]?\d+)\s*,\s*(?P<dy>[+-]?\d+)\s+from\s+(?P<reference>{name})"),
        ),
        (
            "between",
            re.compile(rf"(?P<name>{name})\s+is\s+between\s+(?P<first>{name})\s+and\s+(?P<second>{name})"),
        ),
    )

    for kind, pattern in patterns:
        match = pattern.fullmatch(line.strip())
        if not match:
            continue

        groups = match.groupdict()
        if kind == "absolute":
            value = groups["x"] if axis == "x" else groups["y"]
            return Eq(symbols(f"{axis}_{groups['name']}"), int(value))

        if kind == "offset":
            value = groups["dx"] if axis == "x" else groups["dy"]
            return Eq(
                symbols(f"{axis}_{groups['name']}"),
                symbols(f"{axis}_{groups['reference']}") + int(value),
            )

        return Eq(
            2 * symbols(f"{axis}_{groups['name']}"),
            symbols(f"{axis}_{groups['first']}") + symbols(f"{axis}_{groups['second']}"),
        )

    raise ValueError(f"Nieznany format linii: {line!r}")


def solveX(lines: list[str], target_name: str) -> int:
    equations = []
    for line in lines:
        equations.append(createEquation(line, "x"))

    variables = set()
    for equation in equations:
        variables.update(equation.free_symbols)
    variables = sorted(variables, key=str)

    solution_set = linsolve(equations, variables)
    if not solution_set:
        raise ValueError("Układ równań dla x jest sprzeczny")

    solution = next(iter(solution_set))
    values = {}
    for variable, value in zip(variables, solution):
        values[variable] = value

    answer = values[symbols(f"x_{target_name}")]
    if answer.free_symbols.intersection(variables):
        raise ValueError(f"Współrzędna x punktu {target_name} nie jest jednoznaczna: {answer}")
    if answer.is_integer is not True:
        raise ValueError(f"Współrzędna x punktu {target_name} nie jest całkowita: {answer}")

    return int(answer)


def solveY(lines: list[str], target_name: str) -> int:
    equations = []
    for line in lines:
        equations.append(createEquation(line, "y"))

    variables = set()
    for equation in equations:
        variables.update(equation.free_symbols)
    variables = sorted(variables, key=str)

    solution_set = linsolve(equations, variables)
    if not solution_set:
        raise ValueError("Układ równań dla y jest sprzeczny")

    solution = next(iter(solution_set))
    values = {}
    for variable, value in zip(variables, solution):
        values[variable] = value

    answer = values[symbols(f"y_{target_name}")]
    if answer.free_symbols.intersection(variables):
        raise ValueError(f"Współrzędna y punktu {target_name} nie jest jednoznaczna: {answer}")
    if answer.is_integer is not True:
        raise ValueError(f"Współrzędna y punktu {target_name} nie jest całkowita: {answer}")

    return int(answer)

def main() -> None:
    lines = INPUT_PATH.read_text(encoding="utf-8").splitlines()
    target_name = "X"
    x = solveX(lines, target_name)
    y = solveY(lines, target_name)
    print(f"{target_name}: ({x}, {y})")


if __name__ == "__main__":
    main()
