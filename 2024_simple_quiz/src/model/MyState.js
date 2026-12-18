
class MyState {

   constructor() {
        this.my_score = 0;
        this.my_count = 0;
    }

    setScore(value) {
        this.my_score = value;
    }

    setCount(value) {
        this.my_count = value;
    }

    increment() {
        this.my_score = this.my_score + 1;
    }

    zeroScore() {
        this.setScore(0);
        this.setCount(0);
   }

   getScore() {
        return this.my_score;
   }

   getCount() {
        return this.my_count;
   }

}

export default MyState;
