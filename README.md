# test_java_14.12.2026
## А1:
    Вывод : 5[]
    Почему :
    - nextInt() считывает 5, но оставляет символ \n перевода строки.
    - nextLine() считывает остаток текущей строки до \n. В данном случае это пустая строка.
    Исправление:
    int n = sc.nextInt();
    sc.nextLine(); // !
    String name = sc.nextLine();
    System.out.println(n + "[" + name + "]");
    
## A2:
    Вывод : 11 5 16
    Почему :
        В классе есть два поля :
        - score обычное поле. У каждого объекта своё значение.
        - totalScore статическое поле. Оно принадлежит классу Player, поэтому является общим для всех объектов.

## A3 :
    Ответ : нет (не скомпилируется)
    Почему :
        Student наследуется от Person. При создании Student сначала должен выполниться конструктор  Person, но в Person нет конструктора без параметров
    Исправление :
        class Student extends Person {
            int course;

            Student(String name, int course) {
                super(name); // !
                this.course = course;
            }
        }

## A4 :
    Ответ:
    age < 0: -5
    true
    Почему:
        Присваивание происходит только после того, как объект полностью создан.

## A5 :
    Ответ: 3 (После этого программа выбросит исключение: NullPointerException)
    Почему: null не распаковывается в int


## A6:
    Вывод: 
    true
    false
    Почему: Метод equals() написан с неправильным параметром (Point вместо Object), поэтому List.contains() не использует его и сравнивает ссылки на объекты.
    Исправление :
        class Point {
            final int x, y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (!(obj instanceof Point other)) return false;

                return x == other.x && y == other.y;
            }

            @Override
            public int hashCode() {
                return 31 * x + y;
            }
        }


## A7 :
    Ответ:
    [Kazan, Kirov]
    2
    Почему: Метод select() получает разные условия, поэтому каждый раз отбирает города по разным критериям.

## A8 :
    Ответ: [bag, book, cup]
    Почему: Сначала фильтруются товары по цене, затем сортируются по убыванию цены, после чего из объектов Item извлекаются только названия.

## B:
    Ошибка номер 1:
        void withdraw(long amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Сумма должна быть положительной");
            }
            if (amount > balance) {
                throw new IllegalArgumentException("Недостаточно средств");
            }
            balance -= amount;
        }
        // Без проверки на положительность мы вместо списания могли начислить деньги на баланс
    Ошибка номер 2:
        // можно создать кошелёк с отрицательным балансом.
        Wallet(long balance) {
                if (balance < 0) {
                    throw new IllegalArgumentException("Баланс не может быть отрицательным");
                }
                this.balance = balance;
            }
    Ошибка номер 3:
        static boolean transfer(Wallet from, Wallet to, long amount) {
            if (from == null || to == null || amount <= 0) {
                throw new IllegalArgumentException("Некорректные аргументы");
            }

            if (from.balance < amount) {
                return false;
            }

            if (from == to) {
                return true;
            }

            from.withdraw(amount);
            to.deposit(amount);

            return true;
        }
        // если деньги уже списались с первого кошелька, а зачисление во второй завершилось ошибкой, деньги пропадут. И некорректные аргументы должны приводить к исключению, а не просто возвращать false.