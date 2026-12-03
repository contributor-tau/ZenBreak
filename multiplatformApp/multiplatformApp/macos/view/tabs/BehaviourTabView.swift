//
//  BehaviourTabView.swift
//  multiplatformApp
//
//  Created by Giulio Pimenoff Verdolin on 03/09/23.
//

import SwiftUI
import ZenBreakCoreKit

struct BehaviourTabView: View {
    @ObservedObject var viewModel: ZbViewModel
    
    private var frequency: Binding<Int64> { Binding(
        get: {
            viewModel.settings.breakFrequency / 60000
        },
        set: { frequency in
            viewModel.setBreakFrequency(frequency: frequency * 60000)
        }
    )}
    
    /// Break duration in seconds
    private var duration: Binding<Int64> { Binding(
        get: {
            viewModel.settings.breakDuration / 1000
        },
        set: { duration in
            viewModel.setBreakDuration(duration: min(max(duration, 1), 3600) * 1000)
        }
    )}
    
    /// Formats a number of seconds as minutes and seconds, e.g. "1 min 30 sec"
    private func formatSeconds(_ totalSeconds: Int64) -> String {
        let minutes = totalSeconds / 60
        let seconds = totalSeconds % 60
        
        if minutes == 0 {
            return "\(seconds) sec"
        } else if seconds == 0 {
            return "\(minutes) min"
        } else {
            return "\(minutes) min \(seconds) sec"
        }
    }
    
    private var snoozeDuration: Binding<Int64> { Binding(
        get: {
            viewModel.settings.breakSnoozeDuration / 60000
        },
        set: { snoozeDuration in
            viewModel.setBreakSnoozeDuration(snoozeDuration: snoozeDuration * 60000)
        }
    )}
    
    private var skipping: Binding<Bool> { Binding(
        get: {
            viewModel.settings.breakSkip
        },
        set: { skip in
            viewModel.setBreakSkip(skip: skip)
        }
    )}
    
    private var snoozing: Binding<Bool> { Binding(
        get: {
            viewModel.settings.breakSnooze
        },
        set: { snooze in
            viewModel.setBreakSnooze(snooze: snooze)
        }
    )}
    
    var body: some View {
        VStack {
            Stepper(value: frequency, in: 1 ... 1440) {
                Text("Break frequency")
                    .frame(maxWidth: .infinity, alignment: .leading)
                Text("\(frequency.wrappedValue) min")
            }
            
            HStack {
                Text("Break duration")
                    .frame(maxWidth: .infinity, alignment: .leading)
                Text(formatSeconds(duration.wrappedValue))
                    .foregroundStyle(.secondary)
                TextField("Break duration", value: duration, format: .number.grouping(.never))
                    .labelsHidden()
                    .multilineTextAlignment(.trailing)
                    .frame(width: 56)
                Text("sec")
                Stepper("Break duration", value: duration, in: 1 ... 3600)
                    .labelsHidden()
            }
            
            Toggle(isOn: skipping) {
                Text("Allow skipping")
                    .frame(maxWidth: .infinity, alignment: .leading)
            }.toggleStyle(.switch)
            
            Toggle(isOn: snoozing) {
                Text("Allow snoozing")
                    .frame(maxWidth: .infinity, alignment: .leading)
            }.toggleStyle(.switch)
            
            if (snoozing.wrappedValue) {
                Stepper(value: snoozeDuration, in: 1 ... 1440) {
                    Text("Snooze duration")
                        .frame(maxWidth: .infinity, alignment: .leading)
                    Text("\(snoozeDuration.wrappedValue) min")
                }
            }
        }
        .padding(4)
    }
}

struct BehaviourTabView_Previews: PreviewProvider {
    static var previews: some View {
        BehaviourTabView(viewModel: ZbViewModel())
    }
}
