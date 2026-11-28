package net.disableslimechunks.util;

public final class ModrinthUpdateCheckerTest {
	private ModrinthUpdateCheckerTest() { }

	public static void main(String[] args) {
		String response = """
				[
				  {"version_number":"1.0.9","version_type":"release","status":"unlisted","loaders":["fabric"],"game_versions":["26.3"]},
				  {"version_number":"1.0.8","version_type":"release","status":"listed","loaders":["fabric"],"game_versions":["26.3"]},
				  {"version_number":"1.0.7","version_type":"beta","status":"listed","loaders":["fabric"],"game_versions":["26.3"]},
				  {"version_number":"1.0.10","version_type":"release","status":"listed","loaders":["fabric"],"game_versions":["26.2"]},
				  {"version_number":"2.0.0","version_type":"release","status":"listed","loaders":["forge"],"game_versions":["26.3"]}
				]
				""";
		check("1.0.8", ModrinthUpdateChecker.findNewestCompatible(response, "1.0.5", "26.3")
				.orElse(null));
		check("1.0.10", ModrinthUpdateChecker.findNewestCompatible(response, "1.0.5", "26.2")
				.orElse(null));
		check(null, ModrinthUpdateChecker.findNewestCompatible(response, "1.0.8", "26.3")
				.orElse(null));
		check(null, ModrinthUpdateChecker.findNewestCompatible("{}", "1.0.5", "26.3")
				.orElse(null));
		String snapshotResponse = """
				[
				  {"version_number":"1.1.2","version_type":"release","status":"listed","loaders":["fabric"],"game_versions":["26.4"]},
				  {"version_number":"1.1.1","version_type":"release","status":"listed","loaders":["fabric"],"game_versions":["26.4-snapshot-6"]}
				]
				""";
		check("1.1.1", ModrinthUpdateChecker.findNewestCompatible(
				snapshotResponse, "1.1.0", "26.4-snapshot-6").orElse(null));
		check("1.1.2", ModrinthUpdateChecker.findNewestCompatible(
				snapshotResponse, "1.1.0", "26.4").orElse(null));
		String preReleaseResponse = """
				[{"version_number":"1.1.1","version_type":"release","status":"listed","loaders":["fabric"],"game_versions":["26.4-pre-2"]}]
				""";
		check("1.1.1", ModrinthUpdateChecker.findNewestCompatible(
				preReleaseResponse, "1.1.0", "26.4-pre-2").orElse(null));
		System.out.println("Modrinth update selection checks passed.");
	}

	private static void check(String expected, String actual) {
		if (!java.util.Objects.equals(expected, actual)) {
			throw new AssertionError("Expected " + expected + ", got " + actual);
		}
	}
}
