# Coffee Menu Service API

เป็น REST API สำหรับจัดการเมนูกาแฟ (Coffee Menu) พัฒนาด้วย Java 17 และ Spring Boot 3.x โดยจัดการโครงสร้างโปรเจกต์ด้วย Gradle

## การรันโปรเจกต์ (How to Run)
รันแอปพลิเคชันผ่าน Command Line (ใช้ Gradle Wrapper):

./gradlew bootRun

ตัวอย่างการเรียกใช้งาน API

1. ดูเมนูทั้งหมด (GET)
curl -s http://localhost:8080/coffees -w "\n"

2. ดูเมนู 1 รายการตาม ID (GET by ID)
curl -s http://localhost:8080/coffees/1 -w "\n"

3. เพิ่มเมนูใหม่ (POST)
curl -s -X POST -H "Content-Type: application/json" -d "{\"name\":\"Cappuccino\", \"price\":60.0}" http://localhost:8080/coffees -w "\n"

4. แก้ไขเมนูเดิมตาม ID (PUT)
curl -s -X PUT -H "Content-Type: application/json" -d "{\"name\":\"Latte\", \"price\":50.0}" http://localhost:8080/coffees/2 -w "\n"

5. ลบเมนูตาม ID (DELETE)
curl -s -X DELETE http://localhost:8080/coffees/3 -w "\n"


