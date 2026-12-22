use jni::objects::{JClass, JString};
use jni::sys::jstring;
use jni::JNIEnv;

#[no_mangle]
pub extern "system" fn Java_com_cframe_buildprobe_MainActivity_rustMessage(
    mut env: JNIEnv,
    _class: JClass,
) -> jstring {
    let value: JString = env.new_string("CFrame BuildProbe: Rust JNI ARM64 loaded")
        .expect("JNI string allocation failed");
    value.into_raw()
}
