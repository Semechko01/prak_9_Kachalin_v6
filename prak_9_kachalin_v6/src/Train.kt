import kotlin.math.min

open class Train()
{
    var Number = 0;
    var Punkt_Otpravlenia = "Неизвестно"
    var Punkt_Naznachenia = "Неизвестно"
    var Date = "Неизвестно"
    var Time_Otpravlenia = 0
    var Time = 0
    fun GetInfo()
    {
        println(" Номер поезда: ${Number} | Пункт отправления: $Punkt_Otpravlenia | Пункт назначения: $Punkt_Naznachenia\n Дата отправления: $Date ")
    }
    fun GetTimes()
    {
        println(" Время отправления: ${Time_Otpravlenia / 24} часов ${Time_Otpravlenia % 60} минут | Время в пути: ${Time/24} часов ${Time % 60} минут ")
    }
    fun GetFinishTime()
    {
        var minutes = Time_Otpravlenia + Time
        println("Вы приедете в $Punkt_Naznachenia в ${minutes/60%24}:${minutes%60}")
    }
}