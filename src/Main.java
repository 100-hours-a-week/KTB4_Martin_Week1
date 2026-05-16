
class Vehicle{ // 조부모 클래스 입니다. 자식으로 Train, Plane, Car를 가지고 있다고 가정
    //String brand; 아이디어에는 있는데 사용하지 않아 그냥 주석 처리 합니다!
    int speed;
    int price; //자식들의 초기 티켓 값... plane이랑 train 자식에만 있습니다.
    double fuel_eco; // 연비
    int ppl; //Price Per Liter( 리터당 연료 가격 )

    void Move(){
        System.out.println("이동합니다."); //이동 메소드
    }

    void calculation(int distance){
        System.out.println("최종 걸리는 시간은 " + (double)(distance/speed) + "시간 입니다."); //시간 계산
        System.out.println("최종 비용은 " + (int)(distance/fuel_eco*ppl) + "원 입니다"); //가격 계산
    }
}

class Train extends Vehicle{ //교통 수단을 상속받은 기차
    //String LineNum; //선로 번호
    //String TrainNum; //열차 번호
    Train(){
        speed = 400;
        price = 30000;
        fuel_eco = 0.17;
        ppl = 110;
    }
    @Override
    void Move() {
        System.out.println("기차로 이동합니다.");
    }
}

class Plane extends Vehicle{
    //String flightNum;
    Plane(){
        speed = 1000;
        price = 100000;
        fuel_eco = 0.04;
        ppl = 1200;
    }
    @Override
    void Move() {
        System.out.println("비행기로 이동합니다.");
    }
}

class Car extends Vehicle{
    //int wheels;
    Car(){
        speed = 100;
        price = 0;
    }
}

class Gasoline extends Car{
    Gasoline(){
        fuel_eco = 15;
        ppl = 1900;
    }
    @Override
    void Move() {
        System.out.println("가솔린 차량으로 이동합니다.");
    }
}

class Lpg extends Car{
    Lpg(){
        fuel_eco = 10;
        ppl = 900;
    }
    @Override
    void Move() {
        System.out.println("LPG 차량으로 이동합니다.");
    }
}


void main() throws Exception{

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    System.out.println("거리가 얼마나 되나요?");
    int distance = Integer.parseInt(br.readLine()); //거리를 입력 받습니다.
    System.out.println("어떤 교통을 선택하시겠습니까?\n 1. 열차\n 2. 비행기\n 3. 자동차");
    Vehicle v = new Vehicle();

    switch(Integer.parseInt(br.readLine())){
        case 1:
            v = new Train();
            v.Move();
            v.calculation(distance);
            break;
        case 2:
            v = new Plane();
            v.Move();
            v.calculation(distance);
            break;
        case 3:
            System.out.println("어떤 차종을 선택 하시겠습니까? \n 1. 가솔린 \n 2. LPG");
            int ans = Integer.parseInt(br.readLine());
            if (ans == 1){
                v = new Gasoline();
                v.Move();
                v.calculation(distance);;
            }
            else if (ans == 2){
                v = new Lpg();
                v.Move();
                v.calculation(distance);;
            }
            break;
    }
}

