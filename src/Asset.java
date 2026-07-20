public abstract class Asset {
        public int assetCode;
        public String name;
        public double purchasePrice;

        public abstract double getMarketValue();
}
