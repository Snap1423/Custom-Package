package com.kushal.shape;
class Square extends shape{
    Square(int dim1){
        super(dim1,-1);
    }

    // area 
    public int area(){
        return this.dim1 * this.dim1;
    }
}