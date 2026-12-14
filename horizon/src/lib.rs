pub const MOD_ID: &str = "examplemod";

pub fn greeting() -> String {
    format!("Hello from {MOD_ID}")
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn mod_id_is_stable() {
        assert_eq!(MOD_ID, "examplemod");
    }

    #[test]
    fn greeting_uses_mod_id() {
        assert_eq!(greeting(), "Hello from examplemod");
    }
}
