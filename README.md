การออกแบบตัวละครและอุปกรณ์ในเกม RPG
Interface สําหรับตัวละคร
Base Interface: Character เเตกเป็น 2 สาย
getName() : String — ดึงชื่อของตัวละคร
getHP() : int — ดึงค่าพลังชีวิตปัจจุบัน
takeDamage(int amount) : void — คํานวณการลดพลังชีวิตเมื่อโดนโจมตี
equip(Accessory item) : void — สวมใส่อุปกรณ์ให้ตัวละคร เละมี item.applyEffect(this); ข้างใน
unequip(Accessory item): void — ถอดอุปกรณ์ออก  เละมี item.removeEffect(this); ข้างใน
สายอาชีพโจมตี
attack(Character target) : void — โจมตีทางกายภาพใส่เป้าหมาย
guard() : void — ตั้งการ์ดเพื่อลดความเสียหายที่ได้รับในเทิร์นถัดไป
สายอาชีพใช้เวทมนตร์ 
getMana() : int — ดึงค่าพลังเวท (MP) คงเหลือ เพราะโจมตีได้จํากัด
castSpell(Character target): void — ร่ายเวทโจมตีใส่เป้าหมาย
heal(): void — ร่ายเวทฟื้นฟูพลังชีวิต เละพลังเวทให้ตนเอง
Interface สําหรับอุปกรณ์เสริม
Base Interface: Accessory เเล้ว เตกย่อยเป็น 2 อุปกรณ์
getItemName() : String — คืนค่าชื่ออุปกรณ์
อุปกรณ์เพิ่มค่าพลัง (เแหวนพลัง, เกราะ)
getAttackBonus() : int — คืนค่าพลังโจมตีที่เพิ่มขึ้น
getDefenseBonus() : int — คืนค่าพลังป้องกันที่เพิ่มขึ้น
applyEffect(Character wearer): void — มอบเอฟเฟกต์เมื่อตัวละครสวมใส่
removeEffect(Character wearer): void — ถอดเอฟเฟกต์ออกเมื่อตัวละครถอดอุปกรณ์
อุปกรณ์ช่วยการเคลื่อนที่ (รองเท้า)
getSpeedBonus() : double — คืนค่าความเร็วในการเคลื่อนที่ที่เพิ่มขึ้น
applyEffect(Character wearer): void — มอบเอฟเฟกต์เมื่อตัวละครสวมใส่
removeEffect(Character wearer): void — ถอดเอฟเฟกต์ออกเมื่อตัวละครถอดอุปกรณ์
