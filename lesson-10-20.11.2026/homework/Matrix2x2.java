    public class Matrix2x2 {
        private double[][] data;
        private int height;
        private int width;
        
    
        public Matrix2x2() {
            this(0);
        }

        public Matrix2x2(double x, int height, int width) {
            data = new double[height][width];
    
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    data[i][j] = x;
                }
            }

            this.height = height;
            this.width = width;
        }

        public Matrix2x2(double x, int size) {
            this(x, size, size);
        }
    
        public Matrix2x2(double x) {
            this(x, 2, 2);
        }
    
        public Matrix2x2(double[][] arr) {
            height = arr.length;
            width = arr[0].length;
            
            data = new double[height][width];

            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    data[i][j] = arr[i][j];
                }
            }
        }
    
        public Matrix2x2(double a, double b, double c, double d) {  
            this(new double[][]{{a,b},{c,d}});
        }
        
    
        public double get(int i, int j) {
            if (i < 0 || i >= height || j < 0 || j >= width) {
                throw new Error(":/");
            }
    
            return data[i][j];
        }
    
        public void set(int i, int j, double value) {
            if (i < 0 || i >= height || j < 0 || j >= width) {
                throw new Error(":/");
            }
    
            data[i][j] = value;
        }
    
        public double[][] getData () {
            return data;
        }
    
        public int getHeight() {
            return height;
        }
    
        public int getWidth() {
            return width;
        }
        
    
        public Matrix2x2 add(Matrix2x2 matrix) {
            if (!isSquare() || !matrix.isSquare()) {
                throw new Error("=_=");
            }
            
            if (height != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
    
            double[][] newMatrix = copy(data);
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    newMatrix[i][j] += matrix.get(i, j);
                }
            }
    
            return new Matrix2x2(newMatrix);
        }
    
        public void add2(Matrix2x2 matrix) {
            if (!isSquare() || !matrix.isSquare()) {
                throw new Error("=_=");
            }
            
            if (height != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    data[i][j] += matrix.get(i, j);
                }
            }
        }
    
        public Matrix2x2 sub(Matrix2x2 matrix) {
            if (!isSquare() || !matrix.isSquare()) {
                throw new Error("=_=");
            }
            
            if (height != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
    
            double[][] newMatrix = copy(data);
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    newMatrix[i][j] -= matrix.get(i, j);
                }
            }
    
            return new Matrix2x2(newMatrix);
        }
    
        public void sub2(Matrix2x2 matrix) {
            if (!isSquare() || !matrix.isSquare()) {
                throw new Error("=_=");
            }
            
            if (height != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    data[i][j] -= matrix.get(i, j);
                }
            }
        }
    
        public Matrix2x2 multNumber(double x) {
            double[][] newMatrix = copy(data);
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    newMatrix[i][j] *= x;
                }
            }
    
            return new Matrix2x2(newMatrix);
        }
    
        public void multNumber2(double x) {
            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    data[i][j] *= x;
                }
            }
        }
    
        public Matrix2x2 mult(Matrix2x2 matrix) {
            if (width != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
    
            double[][] newMatrix = new double[height][matrix.getWidth()];
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<matrix.getWidth(); j++) {
                    double c = 0.0;
    
                    for (int k=0; k<width; k++) {
                        c += data[i][k]*matrix.get(k, j);
                    }
                    
                    newMatrix[i][j] = c;
                }
            }
    
            return new Matrix2x2(newMatrix);
        }
    
        public void mult2(Matrix2x2 matrix) {
            if (width != matrix.getHeight()) {
                throw new Error("(* ￣︿￣)");
            }
    
            double[][] oldData = copy(data);
            data = new double[height][matrix.getWidth()];
            
            for (int i=0; i<height; i++) {
                for (int j=0; j<matrix.getWidth(); j++) {
                    double c = 0.0;
    
                    for (int k=0; k<width; k++) {
                        c += oldData[i][k]*matrix.get(k, j);
                    }
                    
                    data[i][j] = c;
                }
            }
        }
    
        public double det() {
            double det = 0.0;
            
            if (!isSquare()) {
                
            } else if (width == 2) {
                det = data[0][0]*data[1][1]-data[0][1]*data[1][0];
            } else if (width == 1) {
                det = data[0][0];
            } else {
                for (int m=0; m<height; m++) {
                    double[][] newMatrix = new double[width-1][width-1];
    
                    for (int i=0; i<height; i++) {
                        for (int j=0; j<width; j++) {
                            if (j==m) {
                                continue;
                            } else if (j<m) {
                                newMatrix[i][j] = data[i][j];
                            } else {
                                newMatrix[i][j-1] = data[i][j];
                            }
                        }
                    }
    
                    Matrix2x2 matrix = new Matrix2x2(newMatrix);
                    
                    det += (m%2==0?1:-1)*data[0][m]*matrix.det();
                }
            }
    
            return det;
        }
    
        public void transpon() {
            double[][] newData = new double[width][height];

            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    newData[j][i] = data[i][j];
                }
            }

            data = copy(newData);
        }
    
        public boolean isSquare() {
            return width==height;
        }
    
        public double[][] copy(double[][] matrix) {
            double[][] newMatrix = new double[matrix.length][matrix[0].length];
    
            for (int i=0; i<matrix.length; i++) {
                for (int j=0; j<matrix[0].length; j++) {
                    newMatrix[i][j] = matrix[i][j];
                }
            }
    
            return newMatrix;
        }
    
        public Matrix2x2 inverseMatrix() {
            double det = det();

            if (det == 0) {
                throw new Error("╰（‵□′）╯");
            }

            return new Matrix2x2(data[1][1], -data[0][1], -data[1][0], data[0][0]).multNumber(1/det);
        }

        public Vector2D toVector2D() {
            if (width != 1 && height != 2) {
                throw new Error(",＞﹏＜`");
            }

            return new Vector2D(data[0][0], data[1][0]);
        }
    
        public Matrix2x2 equivalentDiagonal() {
            return new Matrix2x2();
        }
    
        public Vector2D multVector(Vector2D vector) {
            Matrix2x2 result = mult(new Matrix2x2(new double[][]{{vector.getX()}, {vector.getY()}}));

            return result.toVector2D();
        }
    
        public boolean equals(Matrix2x2 matrix) {
            if (height != matrix.getHeight() || width != matrix.getWidth()) {
                return false;
            }

            for (int i=0; i<height; i++) {
                for (int j=0; j<width; j++) {
                    if (data[i][j] != matrix.get(i, j)) {
                        return false;
                    }
                }
            }

            return true;
        }
    
        public String toString() {
            StringBuilder sb = new StringBuilder("["+(height>1?"\n":""));
            
            for (int i=0; i<height; i++) {
                sb.append((height>1?"  ":"")+"[");
                
                for (int j=0; j<width; j++) {
                    sb.append(data[i][j]);
                    if (j+1 != width) {
                        sb.append(", ");
                    }
                }

                sb.append("]"+(i+1 != height?"\n":""));
            }
            
            sb.append((height>1?"\n":"")+"]");

            return sb.toString();
        }
    }