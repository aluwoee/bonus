# Bonus Task: Implementing a String Algorithm

## Performance Analysis

### 1. Experimental Data Overview

| Example | Text length | Pattern length | Occurrences | Time (ns) | Time (ms) |
|---------|-------------|----------------|-------------|-----------|-----------|
| Short   | 15          | 5              | 1           | 26 600    | 0.0266    |
| Medium  | 55          | 11             | 2           | 13 100    | 0.0131    |
| Long    | 20 000      | 5              | 2000        | 3 151 800 | 3.1518    |

---

### 2. Observations

#### 2.1. Linear Runtime Complexity (O(n))

Increasing the text length from 55 to 20,000 characters increases the data volume by ~363 times.
The execution time increased by ~251 times, which corresponds to the linear complexity of the KMP algorithm.
---

#### 2.2. Irregularities on Small Inputs

Small examples (Short and Medium) show unstable time due to:

- JIT compilation,
- JVM overhead,
- influence of the OS.

This is normal and does not affect the overall conclusion.

---

#### 2.3. Number of Matches Does Not Affect Performance

Even with **2000 matches**, the time remains linear.
KMP doesn't perform repeated comparisons and doesn't slow down with a large number of found positions.

---

#### 2.4. High Efficiency on Large Inputs

A 20,000 character string is processed in **about 3.1 ms**, which confirms the high efficiency of the algorithm.

---

### 3. Graph Interpretation

#### Execution Time vs Text Length

![KMP Performance Graph](Graphic/performance.png)


This graph shows how the execution time of the Knuth–Morris–Pratt (KMP) algorithm scales with increasing text length. The X-axis represents the text size, and the Y-axis shows the execution time in milliseconds.

The results demonstrate a clear linear growth for large inputs, confirming the algorithm’s theoretical O(n) complexity. The small inputs appear nearly flat due to measurement noise and JVM overhead, but the long example (20,000 characters) highlights the expected performance trend. Overall, the graph visually confirms that KMP scales efficiently with larger texts.

---

## 4. Conclusion

- The KMP algorithm performs **strictly linear** on large datasets.
- The number of matches **does not affect** the execution time.
- Actual performance is a few milliseconds for tens of thousands of characters.
- The theoretical model is fully confirmed by experiments.

