class Gruz_Train:Train()
{
    var Gruz_kg = 0
    var Gruz_max_kg = 0
    var Tovar = "Неизвестно"
    fun Info_Gruz()
    {
        println(" Поезд везет: $Tovar | Количество: $Gruz_kg кг ")
    }
    fun its_posible()
    {
        var posible = false
        if(Gruz_kg <= Gruz_max_kg)
            posible = true
        println(" Количество: $Gruz_kg кг | Максимальное количество: $Gruz_max_kg кг | Сможет ли он поехать: $posible ")
    }
    fun why_posible()
    {
        if(Gruz_kg > Gruz_max_kg) {
            var change = Gruz_max_kg - Gruz_kg
            println("Вам нужно выгрузить из поездка ${-change} кг и поезд сможет поехать")
        }
        else
            println("Поезду не требуется выгрузка")
    }

}