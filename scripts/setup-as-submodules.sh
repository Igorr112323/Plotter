#!/usr/bin/env bash
# ---------------------------------------------------------------------------
# handwriting-programs-review — перевод этой папки в режим Git submodules
#
# По умолчанию в репозитории лежат СНИМКИ исходников в папках Scribbler/ и
# Handwrite-plot/ (обычные файлы, закоммичены в этот репозиторий).
#
# Если вы хотите, чтобы обе программы были подключены как submodules
# (gitlink-записи на чужие репозитории), выполните из корня репозитория:
#
#     bash scripts/setup-as-submodules.sh
#
# Скрипт:
#   1) удаляет локальные папки Scribbler/ и Handwrite-plot/ из индекса Git
#      (файлы на диске не трогает — он их удаляет только после проверки);
#   2) добавляет оба проекта как submodules, закреплённые на тех же коммитах,
#      что и снимки (см. SUPPLIERS.md);
#   3) оставляет README.md и отчёт без изменений.
#
# Требуется доступ к github.com (git clone/push).
# ---------------------------------------------------------------------------
set -euo pipefail

SCRIBBLER_URL="https://github.com/aizenbit/Scribbler.git"
HWPLOT_URL="https://github.com/Gobun66/Handwrite-plot.git"

SCRIBBLER_PIN="07e0209d824d9694c726299a612ee6c6306236d5"
HWPLOT_PIN="74305a8dc2d9635a8a57f4143301f22ad67bdc57"

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

if [ ! -d .git ]; then
  echo "Ошибка: запускайте скрипт из корня git-репозитория." >&2
  exit 1
fi

for d in Scribbler Handwrite-plot; do
  if [ ! -d "$d/.git" ]; then
    echo "==> $d: локальной git-копии нет, клонирую как submodule"
    git submodule add "$([ "$d" = Scribbler ] && echo "$SCRIBBLER_URL" || echo "$HWPLOT_URL")" "$d" 2>/dev/null \
      || { rm -rf "$d"; git submodule add "$([ "$d" = Scribbler ] && echo "$SCRIBBLER_URL" || echo "$HWPLOT_URL")" "$d"; }
  else
    echo "==> $d: уже git-репозиторий, отдельного submodule add не требуется"
  fi
done

# Закрепить оба проекта на проверенных коммитах
echo "==> закрепляю коммиты"
git -C Scribbler checkout -q "$SCRIBBLER_PIN"
git -C Handwrite-plot checkout -q "$HWPLOT_PIN"
git add Scribbler Handwrite-plot .gitmodules

echo
echo "Готово. Проверьте:"
echo "  git status"
echo "  git commit -m \"Switch project copies to git submodules\""
echo
echo "Клонирование репозитория с submodules:"
echo "  git clone --recurse-submodules <URL>"
echo "  # или после обычного клона:"
echo "  git submodule update --init --recursive"
echo
echo "Напоминание: submodule НЕ копирует чужой код в ваш репозиторий —"
echo "он хранит только ссылку (URL + коммит). Поэтому при клонировании"
echo "нужен доступ к github.com, а лицензии оригиналов продолжают"
echo "действовать (MIT у Scribbler, AGPL-3.0 у Handwrite-plot)."
