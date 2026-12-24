package BLC;

class order
	{
		protected int orderno;
		protected double orderprice;
		protected customer customer;
		
		
		public order(int orderno, double orderprice, BLC.customer customer) {
			super();
			this.orderno = orderno;
			this.orderprice = orderprice;
			this.customer = customer;
		}


		@Override
		public String toString() {
			return "order [orderno=" + orderno + ", orderprice=" + orderprice +"]";
		}
		
		
		
		
	}
	