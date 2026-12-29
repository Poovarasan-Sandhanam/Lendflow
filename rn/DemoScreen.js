import React, {useState} from 'react';
import {Pressable, StyleSheet, Text, View} from 'react-native';

export default function DemoScreen() {
  const [count, setCount] = useState(0);

  return (
    <View style={styles.screen}>
      <Text style={styles.title} accessibilityRole="header">
        Hello from React Native
      </Text>
      <Text style={styles.body}>
        This screen is JavaScript. The rest of LendFlow is Jetpack Compose.
      </Text>
      <Pressable
        accessibilityRole="button"
        onPress={() => setCount(c => c + 1)}
        style={styles.button}>
        <Text style={styles.buttonText}>Taps: {count}</Text>
      </Pressable>
    </View>
  );
}

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    justifyContent: 'center',
    padding: 24,
    gap: 16,
    backgroundColor: '#FFFFFF',
  },
  title: {fontSize: 24, fontWeight: '600', color: '#111111'},
  body: {fontSize: 16, color: '#444444'},
  button: {padding: 16, borderRadius: 12, alignItems: 'center', backgroundColor: '#111111'},
  buttonText: {fontSize: 16, color: '#FFFFFF'},
});
