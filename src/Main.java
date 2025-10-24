import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
public class Main {
    public static void main(String[] args) throws IOException {

        String accessToken ="sl.u.AGFd9iFe2S0lOeg-ZQdcZtltzRDACsHHcOAH9oUJZOCzimC_WfsjmXssyI6gbkWoVDOcLhynfPFb4hrr_ON1XoiyTjQP8n5QRE0W8u-88jIeGt282AR-F3WSD-Euo-Msql8XRygfwEhwSqmWE6dmYHWgR_wc5AXPNXewknfZpvLVhJvYKIXxIvSCfbRiKGC33Z7fUZu_b9I-rj4bybtXhgbZlNtIWhAf70vOfCmrn-6fiXyMAWqXnmCCHW5dMX30XwGhApy_UmotUeltSxWheEbIkMdeOsrf-3T4PXJLDPdLK1MhrEmCo-CDPkYAGyC1VJVd5G4MiFurZFhhSHxxTT61a9pEnJFNLfND9URgJiEBpIualIv7e1kiFspv7dhPDg1u49AOBVJKsxC9nSESfEv1pQrT1GYmNW83IKOK1ir2kO6w9wKoif17VN_m9cbZJPss9GCIgJsewO0cTfSG8eIcYZx91Do-CaEplsaIIb9ebw9nFTJCzZPokZf2YIjfetX2G8lXQH3I7UrsEgCaseN5o7pmHJM2ClQKbfSPATyfG6CnVcWBLksZCdYt2zxK8q03iisk1ess9QMxI7nAYav_Z-OG9xCkOfb0gXkAZWM4o5v5Vng8sHLpouQpr1CXzPLH57JnqLTp4tKVkGwQW2aRn5mvxsEjCsGPregxn7owanc7r4K414MGNmnpCuKAQORMk8Ol6fvsrg0ms64J3IYM7J_iQiLU9NKN2bxier2pjYHwMnyVL-ro9JmssmeAvMA5zF_XfYcew4G-S4OwEFdWS1WHph7lhpcnv34sSRbwlDDcyWpe1Y1qnoTRoEzsBsHQbnzwE0SpjF3fOta0BB_SRtbX1W6MfdJB_UCwO8Kbb8E9SbLWXrfb1oHkrLJFNMv0xBUez3sxxTNLc4KVjLtpeU4FHUgJ3YeigiTaa9Rvo0h3mEZ--pFZ0VgLBHQ4VSx1wTmzq3uP8XAVzsw9s_tUKBeU8RixaUNdzUWT3lBY7bwtTFw2hbaQmpurMx9lQNe7Zx4Taj0dnn7NF0Vvnvf1cvyi9e8qLGIf8IpXHa2Q7DQaG7whVrMwyUo9RTYfjLS8W-_9Fp2d9B9H8ISidlwjH2XQ0BtL-PfV2GXLw84ihw";

        URL url = new URL("https://api.dropboxapi.com/2/team/get_info");

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + accessToken);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write("{}".getBytes(StandardCharsets.UTF_8));
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String response = in.lines().reduce("", (a, b) -> a + b);
        in.close();

        System.out.println("Response: " + response);
    }
}