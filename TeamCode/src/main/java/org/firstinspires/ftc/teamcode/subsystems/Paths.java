/*
package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final Pose start = new Pose(22.1671, 5.7569, Math.toRadians(90));
    private final Pose path1 = new Pose(22.1671, 10.5786, Math.toRadians(90));
    private final Pose point2 = new Pose(26.4495, 15.8884, Math.toRadians(51.1136));
    private final Pose point3 = new Pose(8.219, 2.9908, Math.toRadians(-86.9323));
    private final Pose point3Control1 = new Pose(7.0182, 25.3968, 0);
    private final Pose point4 = new Pose(59.0488, 128.2285, Math.toRadians(-128.2785));
    private final Pose point4Control1 = new Pose(15.7678, 73.3831, 0);
    private final Pose point5 = new Pose(58.96, 131.741, Math.toRadians(-88.5524));
    private final Pose point6 = new Pose(46.7083, 132.1963, Math.toRadians(90));
    private final Pose point6Control1 = new Pose(63.6334, 88.786, 0);
    private final Pose point7 = new Pose(59.7795, 132.3519, Math.toRadians(-89.0539));
    private final Pose point7Control1 = new Pose(60.4904, 89.304, 0);
    private final Pose point8 = new Pose(10.542, 120.0826, Math.toRadians(6.1078));
    private final Pose point8Control1 = new Pose(34.4531, 122.6412, 0);

    public Path path1() {
        Path path = new Path(new BezierLine(start, path1));
        path.setTangentHeadingInterpolation();
        return path;
    }

    public Path path2() {
        Path path = new Path(new BezierLine(path1, point2));
        path.setTangentHeadingInterpolation();
        return path;
    }

    public Path path3() {
        Path path = new Path(new BezierCurve(point2, point3Control1, point3));
        path.setTangentHeadingInterpolation();
        return path;
    }

    public Path path4() {
        Path path = new Path(new BezierCurve(point3, point4Control1, point4));
        path.setTangentHeadingInterpolation();
        path.reverseHeadingInterpolation();
        return path;
    }

    public Path path5() {
        Path path = new Path(new BezierLine(point4, point5));
        path.setTangentHeadingInterpolation();
        path.reverseHeadingInterpolation();
        return path;
    }

    public Path path6() {
        Path path = new Path(new BezierCurve(point5, point6Control1, point6));
        path.setConstantHeadingInterpolation(point6.getHeading());
        return path;
    }

    public Path path7() {
        Path path = new Path(new BezierCurve(point6, point7Control1, point7));
        path.setTangentHeadingInterpolation();
        path.reverseHeadingInterpolation();
        return path;
    }

    public Path path8() {
        Path path = new Path(new BezierCurve(point7, point8Control1, point8));
        path.setTangentHeadingInterpolation();
        path.reverseHeadingInterpolation();
        return path;
    }
}
*/