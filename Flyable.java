package oop.lsp;

// LSP Compliance คือ Flyable สืบทอดจาก Moveable เพราะการบินคือการเคลื่อนที่รูปแบบหนึ่ง
// นกที่บินได้ทุกตัวจึงสามารถปฏิบัติเหมือนเป็น Moveable ได้โดยไม่เกิดข้อผิดพลาด
public interface Flyable extends Moveable {
    void fly();
}