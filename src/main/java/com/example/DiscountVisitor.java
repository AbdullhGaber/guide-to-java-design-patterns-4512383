package com.example;


public class DiscountVisitor implements Visitor {

  @Override
  public void visit(AdultTicket adultTicket) {
    var newPrice = adultTicket.getPrice() / 2;
    adultTicket.setPrice(newPrice);
  }

  @Override
  public void visit(GroupTicket groupTicket) {
     groupTicket.getElements().forEach(e -> e.accept(this));
  }
  
}
