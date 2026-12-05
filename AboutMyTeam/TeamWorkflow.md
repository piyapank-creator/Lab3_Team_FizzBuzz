# Team Workflow

## Members
| ชื่อ | รหัส | GitHub | Branch | รับผิดชอบ |
|---|---|---|---|---|
| อมลวรรณ พิมพิชัย | 673380608-4 | pattadonkh-bit | Amonwan_xxxx | Fizz (ผลคูณของ 3) และกรณีตัวเลขปกติ |
| ปิยพันธ์ นามสกุล | 673380413-9 | piyapank-creator | Piyapan_xxxx | Buzz (ผลคูณของ 5), สร้าง Team repository และโครงโปรเจกต์ |
| พันทธดลย์ คำนัน | 673380416-3 | amonwan.p@kkumail.com | Phanthadol_xxxx | FizzBuzz (ผลคูณของ 3 และ 5), main แสดงผล 1–100, รวมงาน |

## Workflow
![Team Workflow](workflow.png)

1. แต่ละคนทำงานบน branch ของตัวเอง (ชื่อจริง_รหัส4ตัวท้าย) เท่านั้น ห้าม commit ตรงบน main
2. พัฒนาแบบ TDD: เขียน test ก่อน (Red) → เขียนโค้ดให้ผ่าน (Green) → Refactor และ commit ทุกรอบ
3. ก่อน merge ให้ pull main ล่าสุดมารวมใน branch ตัวเอง แล้วรัน test ให้ผ่านทั้งหมด
4. merge เข้า main ผ่าน Pull Request ตามลำดับ Fizz (อมลวรรณ) → Buzz (ปิยพันธ์) → FizzBuzz (พันทธดลย์)
5. ถ้ามี conflict ให้แก้ร่วมกันในทีม
6. Source code ทั้งหมดอยู่ในโฟลเดอร์ Project
