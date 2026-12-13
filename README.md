# 3.3.4 Image App - Solo makeup

## Overview
This project uses a 2D array of pixels to recolor, rotate, and combine images.
The rotation methods use a 1x2 row vector and a 2x2 transformation matrix.

## Run
On Windows, extract the ZIP and double-click RUN.cmd. The supplied starter library and images are already included. Alternatively, use the following commands in this folder.
- `javac *.java`
- `java AllTests`
- `java ImageApp`
- Open `solo-output/` to view the results.

## Sources and assistance
- PLTW 3.3.4 activity and teacher-approved Picture/Pixel library and image assets.
- Former team materials and class share sheet used as reference with teacher permission.
- ChatGPT assisted in drafting and testing this separate implementation and preparing templates.
- My own modifications and verification: [fill in actual work].
- Matrix multiplication: https://www.mathsisfun.com/algebra/matrix-multiplying.html
- Rotation transformations: https://graphicmaths.com/pure/matrices/matrix-2d-transformations/

The rotation reference uses column vectors in Cartesian coordinates; the app uses row vectors (row, column) with rows increasing downward and adds offsets to keep the new pixel coordinates in bounds.
