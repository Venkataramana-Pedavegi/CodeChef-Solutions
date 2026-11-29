        temperatures.put("Bengaluru", 24);
    }

    @Override
    public String getTemperature(String city) {
        if (city == null || !temperatures.containsKey(city)) {
            return "City not found";
        }

        return city + ": " + temperatures.get(city) + "°C";
    }
}