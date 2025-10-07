package org.amanda;

public sealed interface IAnimal permits IMammal, IReptile{
    void makeSound();
}
