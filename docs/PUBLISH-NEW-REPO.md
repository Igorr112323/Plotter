# Как создать репозиторий `handwriting-programs-review`

В этом рабочем пространстве **создать новый репозиторий нельзя**: токен GitHub
не имеет права `createRepository` (проверено — ответ
`GraphQL: Resource not accessible by integration (createRepository)`).
Push в уже существующий репозиторий работает, поэтому всё готово здесь,
в ветке `arena/a4da4436-plotter` репозитория `Igorr112323/Plotter`.

Ниже — **два способа** получить отдельный приватный репозиторий
`handwriting-programs-review`. Выберите любой.

---

## Способ 1. Через GitHub CLI за одну минуту (нужен вход `gh auth login` на вашей машине)

```bash
# 1) создать приватный репозиторий
gh repo create handwriting-programs-review --private \
  --description "Обзор Scribbler и Handwrite-plot: снимки исходников и отчёт"

# 2) забрать готовые файлы из ветки и отправить их в новый репозиторий
git clone --branch arena/a4da4436-plotter \
  https://github.com/Igorr112323/Plotter.git /tmp/hwr
cd /tmp/hwr
git checkout --orphan main
git add -A
git reset --hard
# (если нужна чистая история — можно оставить один коммит)
git commit -m "Scribbler and Handwrite-plot review"
git remote set-url origin https://github.com/Igorr112323/handwriting-programs-review.git
git push -u origin main
```

Если хотите **сохранить историю** (два коммита: пустой Initial + обзор):

```bash
git clone --branch arena/a4da4436-plotter \
  https://github.com/Igorr112323/Plotter.git handwriting-programs-review
cd handwriting-programs-review
git remote set-url origin https://github.com/Igorr112323/handwriting-programs-review.git
git push -u origin arena/a4da4436-plotter:main
```

> Проверьте подозрительные предупреждения: это ваш же код, ничего
> постороннего в коммите нет.

---

## Способ 2. Вручную, через веб-интерфейс GitHub

1. Откройте https://github.com/new
2. **Repository name:** `handwriting-programs-review`
3. **Visibility:** **Private** (важно: внутри AGPL-3.0-код Handwrite-plot)
4. **Не** добавляйте README/.gitignore/LICENSE (они уже есть в файлах).
5. Создайте репозиторий — GitHub покажет команды. Выполните:

```bash
git clone --branch arena/a4da4436-plotter \
  https://github.com/Igorr112323/Plotter.git /tmp/hwr
cd /tmp/hwr
git remote set-url origin https://github.com/Igorr112323/handwriting-programs-review.git
git push -u origin arena/a4da4436-plotter:main
```

Или просто скачайте ZIP ветки (`Code → Download ZIP`), распакуйте и
загрузите через **Add file → Upload files** на странице нового репозитория.

---

## Что попадёт в репозиторий

```
README.md                          — полный отчёт на русском
docs/
  PUBLISH-NEW-REPO.md              — этот файл (можно удалить после публикации)
  example-handwrite-page.png       — реальный лист, сгенерированный при проверке
  screenshot-handwrite-plot.png    — скриншот интерфейса Handwrite-plot
Scribbler/                         — снимок исходников (MIT), + SOURCE.md
Handwrite-plot/                    — снимок исходников (AGPL-3.0), + SOURCE.md
scripts/setup-as-submodules.sh     — переключение снимков на submodules
.gitignore                         — чтобы данные/сборки не попадали в git
```

Коммит-источник: `da95cc0` в ветке `arena/a4da4436-plotter`
(161 файл, ~598 000 строк).

---

## Альтернатива без нового репозитория

Если создавать отдельный репозиторий не хочется, всё уже лежит в текущем:
ветка `arena/a4da4436-plotter` репозитория `Igorr112323/Plotter`.
Ссылка на файлы:

- отчёт: `README.md`
- исходники: `Scribbler/`, `Handwrite-plot/`

Можно позже перенести папки в новый репозиторий, просто скопировав их —
история не обязательна.

---

## После публикации — чек-лист

- [ ] Репозиторий **приватный** (иначе публикуется копия AGPL-кода — это
      допустимо только с открытием всего репозитория под AGPL-3.0 и
      сохранением `LICENSE`; см. раздел «Лицензии» в README).
- [ ] `Scribbler/LICENSE` (MIT) и `Handwrite-plot/LICENSE` (AGPL-3.0) на месте.
- [ ] `Handwrite-plot/THIRD_PARTY.md` и `AI.md` не удалены.
- [ ] Описание репозитория (по желанию):
      «Обзор Scribbler (MIT) и Handwrite-plot (AGPL-3.0): снимки исходников,
      сравнение, инструкции, результаты проверки».
- [ ] Удалить `docs/PUBLISH-NEW-REPO.md`, если не нужен.
