import java.awt.PageAttributes

class Passenger_train:Train()
{
    var Passangers = 0
    var maxPassengers = 0
    fun GetPassangers()
    {
        println("Количество пассажиров: ${Passangers}")
    }
    fun Posible_Set_Passangers_In_Train()
    {
        if(Passangers <= maxPassengers)
        {
            println("пассажиров больше чем вмещает поезд")
        }
        else
            println("Для всех есть место")
    }
    fun Why_Posinle_Set_Passangers()
    {
        if(Passangers > maxPassengers)
        {
            var change = maxPassengers - Passangers;
            println("Вам нужно переместить в другой поезд ${-change} пассажиров")
        }
        else
            println("Места для всех пассажиров есть")
    }



}