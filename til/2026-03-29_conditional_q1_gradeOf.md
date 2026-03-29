# ConditionalPractice Q1: 成績判定 (gradeOf)

## 問題
点数(0～100)から成績を返す。90以上→A, 80以上→B, 60以上→C, それ以外→D, 範囲外→Invalid

## 自分の回答
```java
if (score > 100) return "Invalid";
if (score >= 90) return "A";
if (score >= 80) return "B";
if (score >= 60) return "C";
return "D";
```

## フィードバック
- **バグ**: `score < 0` のケースが抜けていた → `gradeOf(-1)` が `"D"` になってしまう
- **修正**: `if (score < 0 || score > 100) return "Invalid";`
- コード構造自体は問題なし。ガード節（早期リターン）で上から順に絞り込むスタイルは可読性が高い

## 学び
- 境界値（上限だけでなく下限）を意識する
- 「範囲外」と言われたら両端をチェックする癖をつける
