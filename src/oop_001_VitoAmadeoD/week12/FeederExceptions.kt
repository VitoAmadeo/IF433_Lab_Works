package oop_001_VitoAmadeoD.week12

sealed class FeederException(msg: String) : Exception(msg)

class FoodEmptyException(requested: Int, available: Int) :
    FeederException("Kibble is not enough, needed $requested gr, available $available gr")

class DispenserJamException :
    FeederException("Dispenser Error")

