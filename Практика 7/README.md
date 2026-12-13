# Java: сборник заданий по очередям и деку

Java 17+. Каждая задача находится в отдельной папке и запускается отдельно.
Готовые Stack, Queue, Deque и ArrayDeque не используются.

## task1_linked_event_queue
LinkedEventQueue — односвязная FIFO-очередь с head и tail. Элемент Event(time,id).
Методы enqueue(time,id), dequeue(), front(), size(), isEmpty().
front/dequeue на пустой очереди выбрасывают IllegalStateException.
Модульные тесты JUnit 5 находятся в src/test/java. Запуск тестов: `mvn test`.

## task2_rotate_queue
Ввод: n k, затем n целых чисел. Первые k элементов перемещаются в хвост очереди
с сохранением порядка. Реализована собственная связная очередь.

## task3_word_deque
Дек на кольцевом массиве ёмкостью 500. Команды читаются построчно до EXIT.
Команды: ADD_FIRST word, ADD_LAST word, REMOVE_FIRST, REMOVE_LAST, FIRST,
LAST, SIZE, EMPTY. Регистр не важен; некорректная команда/аргументы,
переполнение и операции над пустым деком печатают ERROR.
