# attendee-enrol-cam — guided enrolment for attendees

_Working notes for a small project. Work in progress. Things move around between releases._

## Where it is at

A guided capture screen that coaches the attendee into a good enrolment photo before saving them. The use case I had in mind: matches ticket holders to the photo they registered with at the gate.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Overridden signatures follow the SDK reference. If your SDK build differs slightly, the compiler will tell you where.
- Retake is cheap and bad enrolments are expensive. Do not skip the review step.
- The capture module is optional in the SDK. Add its aar next to the main one.
- Gates peak in bursts. Throughput beats perfection, so keep the frame gap low and always have a manual lane.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.78 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] SDK-driven oval capture with coaching
- [ ] Capture two angles per person
- [ ] Show the quality report on the review panel
- [ ] Re-enrol flow for people who keep failing
- [ ] Large-text mode for assisted enrolment

## Running it

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/` (plus the capture module for the guided screen).
2. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Deploy to a phone, not an emulator.
5. Tap *Start enrolment*, follow the oval, then fill in the name and the ticket no. on the review panel.

## See also

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
