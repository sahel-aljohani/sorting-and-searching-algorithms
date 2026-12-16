[English](README.md) | **العربية**

<div dir="rtl">

# خوارزميات الترتيب والبحث

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Algorithms](https://img.shields.io/badge/Topic-Algorithms-green?style=flat)

تطبيق بلغة جافا لثلاث خوارزميات ترتيب مشهورة، وخوارزميتين بحث.

## الترتيب: `SortingAlgorithms.java`
| الخوارزمية | الفكرة | التعقيد الزمني |
|---|---|---|
| Bubble Sort | يبدّل كل عنصرين جنب بعض إذا كان ترتيبهم غلط، ويكرر | O(n²) |
| Selection Sort | يدور على أصغر عنصر باقي ويحطه في أول مكان فاضي | O(n²) |
| Insertion Sort | يدخّل كل عنصر في مكانه الصح داخل الجزء المرتب | O(n²)، وO(n) لو كانت المصفوفة مرتبة أصلاً |

## البحث: `SearchAlgorithms.java`
| الخوارزمية | الفكرة | التعقيد الزمني |
|---|---|---|
| Linear Search | يفحص العناصر واحد واحد، ويشتغل على أي مصفوفة | O(n) |
| Binary Search | يقسم مجال البحث على 2 كل خطوة، ولازم المصفوفة تكون مرتبة | O(log n) |

دالتين البحث ترجّع مكان القيمة (index)، أو `-1` إذا ما لقتها.

## هيكل المشروع
```
sorting-and-searching-algorithms/
├── src/
│   ├── SortingAlgorithms.java   # Bubble و Selection و Insertion
│   └── SearchAlgorithms.java    # البحث الخطي والثنائي
└── docs/
    ├── WALKTHROUGH.md           # الشرح خطوة خطوة مع أمثلة (إنجليزي)
    └── WALKTHROUGH.ar.md        # الشرح خطوة خطوة مع أمثلة (عربي)
```

## طريقة التشغيل
```bash
javac src/*.java
java -cp src SortingAlgorithms
java -cp src SearchAlgorithms
```

## مثال على البحث
البحث الخطي يشتغل على مصفوفة مو مرتبة، والبحث الثنائي على مصفوفة مرتبة:

</div>

```
Linear Search - enter a number: 10
Value 10 -> 3
Binary Search - enter a number: 55
Value 55 -> 6
```

<div dir="rtl">

## شرح الكود
كل خوارزمية مشروحة خطوة خطوة، مع تتبع على مصفوفة حقيقية، في **[docs/WALKTHROUGH.ar.md](docs/WALKTHROUGH.ar.md)**.

---
*عمل جامعي، نظم المعلومات، جامعة طيبة.*

</div>
