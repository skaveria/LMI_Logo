$fn=96;

scale([0.118, 0.118, 1]) {
  translate([70, 125, 0]) {
    scale([0.850, 0.850, 1]) {
      union() {
        translate([0, 270, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            polygon(points=[[0, 0], [0, 188], [54, 188], [54, 54], [190, 54], [190, 0]]);
        }
        translate([244, 270, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            polygon(points=[[0, 0], [0, 188], [54, 188], [140, 44], [226, 188], [280, 188], [280, 0], [226, 0], [226, 100], [166, 0], [112, 0], [52, 100], [52, 0]]);
        }
        translate([578, 270, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            polygon(points=[[0, 0], [0, 188], [54, 188], [54, 0]]);
        }
        translate([0, 0, 0]) {
          difference() {
            linear_extrude(height=2, center=false, convexity=10)
              square([632, 216], center=false);
            translate([54, 54, -1]) {
              linear_extrude(height=4, center=false, convexity=10)
                square([235, 108], center=false);
            }
            translate([343, 54, -1]) {
              linear_extrude(height=4, center=false, convexity=10)
                square([235, 108], center=false);
            }
          }
        }
        translate([171.500, 108, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            circle(r=40, $fn=96);
        }
        translate([474, 108, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            circle(r=40, $fn=96);
        }
        translate([171.500, 108, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            polygon(points=[[-27, 0], [27, 0], [27, -162], [54, -162], [0, -232], [-54, -162], [-27, -162]]);
        }
        translate([474, 108, 0]) {
          linear_extrude(height=2, center=false, convexity=10)
            polygon(points=[[0, -27], [212, -27], [212, -54], [266, 0], [212, 54], [212, 27], [0, 27]]);
        }
      }
    }
  }
}
