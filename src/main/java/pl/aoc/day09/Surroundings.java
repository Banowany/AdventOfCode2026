package pl.aoc.day09;

public record Surroundings(char left, char up, char down, char right) {

    private ConnectStatus getConnectStatusForLeft() {
        if (left == '.')
            return ConnectStatus.I_DO_NOT_KNOW;
        if (left == '-' || left == 'F' || left == 'L') {
            return ConnectStatus.CONNECTED;
        }
        return ConnectStatus.NOT_CONNECTED;
    }

    private ConnectStatus getConnectStatusForUp() {
        if (up == '.')
            return ConnectStatus.I_DO_NOT_KNOW;
        if (up == '|' || up == 'F' || up == '7') {
            return ConnectStatus.CONNECTED;
        }
        return ConnectStatus.NOT_CONNECTED;
    }

    private ConnectStatus getConnectStatusForDown() {
        if (down == '.')
            return ConnectStatus.I_DO_NOT_KNOW;
        if (down == '|' || down == 'L' || down == 'J') {
            return ConnectStatus.CONNECTED;
        }
        return ConnectStatus.NOT_CONNECTED;
    }

    private ConnectStatus getConnectStatusForRight() {
        if (right == '.')
            return ConnectStatus.I_DO_NOT_KNOW;
        if (right == '-' || right == '7' || right == 'J') {
            return ConnectStatus.CONNECTED;
        }
        return ConnectStatus.NOT_CONNECTED;
    }

    public boolean canWeUseThisConnectionHere(char connection) {
        var left = getConnectStatusForLeft();
        var up = getConnectStatusForUp();
        var down = getConnectStatusForDown();
        var right = getConnectStatusForRight();

        if (connection == '-') {
            return isAllowed(left) && isAllowed(right)
                && isNotConnected(up) && isNotConnected(down);
        }

        if (connection == '|') {
            return isAllowed(up) && isAllowed(down)
                && isNotConnected(left) && isNotConnected(right);
        }

        if (connection == 'F') {
            return isAllowed(down) && isAllowed(right)
                && isNotConnected(left) && isNotConnected(up);
        }

        if (connection == '7') {
            return isAllowed(down) && isAllowed(left)
                && isNotConnected(up) && isNotConnected(right);
        }

        if (connection == 'L') {
            return isAllowed(up) && isAllowed(right)
                && isNotConnected(left) && isNotConnected(down);
        }

        if (connection == 'J') {
            return isAllowed(up) && isAllowed(left)
                && isNotConnected(down) && isNotConnected(right);
        }

        return false;
    }

    private boolean isAllowed(ConnectStatus status) {
        return status == ConnectStatus.CONNECTED
            || status == ConnectStatus.I_DO_NOT_KNOW;
    }

    private boolean isNotConnected(ConnectStatus status) {
        return status == ConnectStatus.NOT_CONNECTED
            || status == ConnectStatus.I_DO_NOT_KNOW;
    }
}
