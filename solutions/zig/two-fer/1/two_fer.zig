const std = @import("std");

pub fn twoFer(buffer: []u8, name: ?[]const u8) ![]u8 {
    return std.mem.print(buffer, "One for {s}, one for me.",.{nameParser(name)});
}

fn nameParser(name: ?[]const u8) []const u8 {
    return name orelse "you";
}
