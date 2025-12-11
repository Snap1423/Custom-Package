package com.kushal.shape;
class Rectangle extends shape{
    Rectangle(int dim1,int dim2){
        super(dim1,dim2);
    }

    // area 
    public int area(){
        return this.dim1 * this.dim2;
    }
}
