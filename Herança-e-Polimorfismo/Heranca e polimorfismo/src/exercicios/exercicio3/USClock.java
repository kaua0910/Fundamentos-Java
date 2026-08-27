package exercicios.exercicio3;

public non-sealed class USClock extends Clock {

    public String periodIndicator;

    public String getPeriodIndicator() {
        return periodIndicator;
    }

    public void setAfeterMidday(){
        this.periodIndicator = "PM";
    }
    public void setbefferorMidday(){
        this.periodIndicator = "AM";
    }

    public void setHour(int hour) {
    setbefferorMidday();
    if (((hour >=12) && (hour <=23))){
        this.hour = hour - 12;
}
    else if (hour >=24){
this.hour = 0;
}
    else {
    this.hour = hour;
}

    }

    @Override
    public Clock convert(Clock clock, USClock usClock) {
        return null;
    }

    @Override
    public Clock convert(Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();
        switch (clock) {
            case USClock  usClock ->{
            this.hour = usClock.getHour();
            this.periodIndicator = usClock.getPeriodIndicator();
            }

            case BRLClock brlClock -> this.setHour(brlClock.getHour());


        }
        return this;
    }


    @Override
    public String getTIme() {
        return super.getTIme() + ":" + this.periodIndicator;
    }
}
