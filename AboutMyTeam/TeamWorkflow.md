# Team Workflow

โปรเจกต์ **FizzBuzz** สำหรับวิชา CP353004 Software Engineering (Lab 3: Configuration Management using Git)
พัฒนาด้วยภาษา Java ตามกระบวนการ Test-Driven Development (TDD) โดยใช้ JUnit 5 สำหรับ Unit testing

## Members

| ชื่อ - นามสกุล | รหัสนักศึกษา | GitHub | Branch | หน้าที่รับผิดชอบ |
|---|---|---|---|---|
| อมลวรรณ พิมพิชัย | 673380608-4 | [AmonwanP](https://github.com/AmonwanP) | `Amonwan_6084` | **Fizz**: ผลคูณของ 3 และกรณีตัวเลขปกติ |
| ปิยพันธ์ แก้วเก็บคำ | 673380413-9 | [piyapank-creator](https://github.com/piyapank-creator) | `Piyapan_4139` | **Buzz**: ผลคูณของ 5, สร้าง Team repository และโครงโปรเจกต์ |
| พันทธดลย์ คำนัน | 673380416-3 | [pattadonkh-bit](https://github.com/pattadonkh-bit) | `Pattadon_4163` | **FizzBuzz**: ผลคูณของ 3 และ 5, `main` แสดงผล 1–100, รวมงาน |

## Workflow Diagram

![Team Workflow]

## ขั้นตอนการทำงานร่วมกัน

1. **ตั้งค่า Repository:** ผู้สร้าง repo สร้าง Team repository เพิ่มสมาชิกเป็น Collaborators และวางโครงโปรเจกต์ไว้ในโฟลเดอร์ `Project`
2. **สร้าง Branch:** สร้าง branch ของสมาชิกแต่ละคนจาก `main` โดยตั้งชื่อเป็นชื่อจริงตามด้วยรหัส 4 ตัวท้าย เช่น `Somsri_1234`
3. **Clone งานมาที่เครื่อง:** สมาชิกแต่ละคน clone repository และสลับไปทำงานบน branch ของตัวเอง
4. **พัฒนาแบบ TDD:** ทำงานเป็นรอบ ๆ และ commit ทุกรอบ
   - **Red:** เขียน test ก่อน แล้วรันให้เห็นว่า test ไม่ผ่าน
   - **Green:** เขียนโค้ดเท่าที่จำเป็นให้ test ผ่าน
   - **Refactor:** ปรับโค้ดให้อ่านง่ายขึ้น โดย test ทั้งหมดยังต้องผ่าน
5. **Push งาน:** push commit ขึ้น branch ของตัวเองบน GitHub
6. **รวมงานล่าสุดก่อน merge:** ดึง `main` ล่าสุดมา merge เข้า branch ตัวเอง แก้ conflict (ถ้ามี) แล้วรัน test ให้ผ่านทั้งหมด
7. **Pull Request / Review:** เปิด Pull Request จาก branch ตัวเองเข้า `main` ให้เพื่อนในทีมตรวจก่อนกด Merge
8. **Merge ตามลำดับ:** ① Fizz (อมลวรรณ) → ② Buzz (ปิยพันธ์) → ③ FizzBuzz (พันทธดลย์)

## กฎของทีม

- ทำงานบน branch ของตัวเองเท่านั้น **ห้าม commit ตรงบน `main`**
- ดึง `main` ล่าสุดทุกครั้งก่อนเริ่มงานและก่อน merge
- รัน test ให้ผ่านทั้งหมดก่อนเปิด Pull Request
- ห้ามใช้ `git push --force` กับ Team repository
- Source code ทั้งหมดอยู่ในโฟลเดอร์ `Project`
- เมื่อเกิด conflict ให้แก้ไขร่วมกันในทีม แล้ว commit และรัน test ใหม่

## คำสั่ง Git ที่ใช้

```bash
# เริ่มงานครั้งแรก
git clone https://github.com/piyapank-creator/Lab3_Team_FizzBuzz.git
cd Lab3_Team_FizzBuzz
git checkout Piyapan_4139   # เปลี่ยนเป็น branch ของตัวเอง

# ระหว่างทำงาน (ทุกรอบของ TDD)
git add .
git commit -m "Add test for Buzz (red)"
git push origin Piyapan_4139

# ก่อน merge: รวม main ล่าสุดเข้า branch ตัวเอง
git checkout main
git pull origin main
git checkout Piyapan_4139
git merge main
cd Project
mvn test
```

## รูปแบบ Commit Message

| ขั้น TDD | ตัวอย่าง |
|---|---|
| Red | `Add test for Fizz (red)` |
| Green | `Implement Fizz (green)` |
| Refactor | `Refactor FizzBuzz convert method` |

## โครงสร้างโปรเจกต์

```
Lab3_Team_FizzBuzz/
├── README.md
├── AboutMyTeam/
│   ├── TeamWorkflow.md
│   └── workflow.png
└── Project/
    ├── pom.xml
    └── src/
        ├── main/java/FizzBuzz.java
        └── test/java/FizzBuzzTest.java

