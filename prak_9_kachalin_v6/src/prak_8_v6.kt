import java.lang.NumberFormatException

fun main()
{
    try
    {
        var G_Train = Array(2) { i -> Gruz_Train() }
        for (i in 0..1) {
            println("${i + 1} Поезд")
            print("Номер: ")
            G_Train[i].Number = readln()!!.toInt()
            print("Пункт назначения: ")
            G_Train[i].Punkt_Naznachenia = readln()
            print("Пункт отправления: ")
            G_Train[i].Punkt_Otpravlenia = readln()
            while(true)
            {
                print("Время отправки(в минутах): ")
                var a = readln()!!.toInt()
                if(a >= 0) {
                    G_Train[i].Time_Otpravlenia = a
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            while(true)
            {
                print("Время в пути(в минутах): ")
                var b = readln()!!.toInt()
                if(b >= 0) {
                    G_Train[i].Time = b
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            print("Дата отправки: ")
            G_Train[i].Date = "12.11.2011"
            while(true)
            {
                print("Количество груза(кг): ")
                var d = readln()!!.toInt()
                if(d >= 0) {
                    G_Train[i].Gruz_kg = d
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            while(true)
            {
                print("Максимальное Количество груза(кг): ")
                var d = readln()!!.toInt()
                if(d >= 0) {
                    G_Train[i].Gruz_max_kg = d
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            print("Какой груз: ")
            G_Train[i].Tovar = readln()

        }
        for (i in 0..1) {
            G_Train[i].GetInfo()
            G_Train[i].GetTimes()
            G_Train[i].GetFinishTime()
            G_Train[i].Info_Gruz()
            G_Train[i].its_posible()
            G_Train[i].why_posible()
        }
        var P_Train = Array(2) { i -> Passenger_train() }
        for (i in 0..1) {
            println("${i + 1} Поезд")
            print("Номер: ")
            P_Train[i].Number = readln()!!.toInt()
            print("Пункт назначения: ")
            P_Train[i].Punkt_Naznachenia = readln()
            print("Пункт отправления: ")
            P_Train[i].Punkt_Otpravlenia = readln()
            while(true)
            {
                print("Время отправки(в минутах): ")
                var a = readln()!!.toInt()
                if(a >= 0) {
                    P_Train[i].Time_Otpravlenia = a
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            while(true)
            {
                print("Время в пути(в минутах): ")
                var b = readln()!!.toInt()
                if(b >= 0) {
                    P_Train[i].Time = b
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            print("Дата отправки: ")
            P_Train[i].Date = "12.11.2011"
            while(true)
            {
                print("Количество пассажиров: ")
                var d = readln()!!.toInt()
                if(d >= 0) {
                    P_Train[i].Passangers = d
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }
            while(true)
            {
                print("Максимальное Количество пассажиров: ")
                var d = readln()!!.toInt()
                if(d >= 0) {
                    P_Train[i].maxPassengers = d
                    break
                }
                else
                    println("Нельзя писать минусовое число")
            }

        }
        for (i in 0..1) {
            P_Train[i].GetInfo()
            P_Train[i].GetTimes()
            P_Train[i].GetFinishTime()
            P_Train[i].GetPassangers()
            P_Train[i].Posible_Set_Passangers_In_Train()
            P_Train[i].Why_Posinle_Set_Passangers()
        }
    }
    catch(e:NumberFormatException)
    {
        println("Неверный тип данных")
    }

}

