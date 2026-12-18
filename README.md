# Практичсекая работа №7. Исчисления и абстрактная интерпретация
## Цель работы
Исследование проблем вычислимости без использования абстрактной машины Тьюринга.

## Вариант задания
**Вариант 13.**  
Часть 1. $f(x) = sign\ x$
Часть 2. Программная процедура для абстрактной интерпретации предлагается 
студентом

## Часть 1

### Исходный код программной реализации

```
public class Prac7 {

    interface Step {
        int apply(int n, int prev);
    }

    static int primRec(int base, Step step, int n) {
        int acc = base;
        for (int i = 0; i < n; i++) {
            acc = step.apply(i, acc);
        }
        return acc;
    }

    static int sg(int n) {
        return primRec(0, (i, prev) -> 1, n);
    }

    static int sgFast(int n) {
        return n == 0 ? 0 : 1;
    }

    static int sign(int x) {
        if (x == Integer.MIN_VALUE) {
            return -1;
        }

        long lx = x;
        long ax = lx < 0 ? -lx : lx;
        int s = sgFast((int) ax);
        return lx < 0 ? -s : s;
    }

    public static void main(String[] args) {
        int[] xs = {
            0, 1, 5, -1, -5,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE
        };

        for (int x : xs) {
            System.out.println("sign(" + x + ") = " + sign(x));
        }
    }
}
```

### Пример работы программы

```
sign(0) = 0
sign(1) = 1
sign(5) = 1
sign(-1) = -1
sign(-5) = -1
sign(2147483647) = 1
sign(-2147483648) = -1
```

## Часть 2

### Выбранная процедура 

```
void P(int a, int b) {
    int x = a + b;
    int y = a * a;
    int z = -b;
    if (x > 0) {
        y = y + 1;
        z = x - 1;
    } else {
        y = y - 1;
        z = x + 1;
    }
    int w = y * z;
    int v = w + 1;
    int u = v * v;
    int t = u - u;
}
```

## Абстрактная область знаков

Используем множество подмножеств `{−, 0, +}`:

- `⊤ = {−, 0, +}` — знак неизвестен;
- `{0, +}` — неотрицательное значение;
- `{−, 0}` — неположительное значение;
- `{+}` — строго положительное;
- `{−}` — строго отрицательное;
- `{0}` — ноль.

## Итоговые знаки всех переменных

| Переменная | Знак |
|---|---|
| `a` | `⊤` |
| `b` | `⊤` |
| `x` | `⊤` |
| `y` | `⊤` |
| `z` | `⊤` |
| `w` | `⊤` |
| `v` | `⊤` |
| `u` | `{0,+}` |
| `t` | `{0}` |