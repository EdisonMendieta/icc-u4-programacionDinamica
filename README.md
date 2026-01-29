## Programación Dinamica
Estudiante: Edison Jahir Mendieta Armijos

## Analisis

### Fibonacci Recursivo 
metodo que aplica la recursion pero que supone una complejidad de iempo: O(2ⁿ)
y espacio: O(n) 

```java
public long fibonaci(int n) {
    if (n <= 1) {
        return n;
    }
    return fibonaci(n - 1) + fibonaci(n - 2);
}
```

### fibonaciTD
Este metodo se mejora enormemente el tiempo con una complejidad de 
tiempo: O(n) y espacio: O(n)

```java

Map<Integer, Long> memo = new HashMap<>();

public long fibonaciTD(int n) {

    if (n <= 1)
        return n;

    if (memo.containsKey(n))
        return memo.get(n);

    long resultado = fibonaciTD(n - 1) + fibonaciTD(n - 2);
    memo.put(n, resultado);

    return resultado;
}
```

### fibonacBU

Este metodo nos da una mejoras en su complejidad Tiempo: O(n)

Espacio: O(n)

```java
public long fibonacBU(int n) {

    if (n <= 1) {
        return n;
    }

    long[] dp = new long[n + 1];
    dp[0] = 0;
    dp[1] = 1;

    for (int i = 2; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2];
    }

    return dp[n];
}
```


### fibonaciOptimo 
se pudo observar un cambio minimo en el tiempo de ejecucionpero teniendo como 
mejora la complejidad espacial a O(1)

```java
//O(n) <- tiempo. O(1) <-espacio
public long fibonacOptimo(int n) {
    if (n <= 1) return n;

    long a = 0, b = 1;
    for (int i = 2; i <= n; i++) {
        long c = a + b;
        a = b;
        b = c;
    }
    return b;
}
```

### Evidencias
![alt text](<Assets/Captura de pantalla 2026-01-29 103931.png>)

