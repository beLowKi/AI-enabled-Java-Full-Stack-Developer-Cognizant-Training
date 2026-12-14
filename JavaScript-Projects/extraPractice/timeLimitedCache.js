
var TimeLimitedCache = function () {
    // { key: { value: <valueOfKey>, expireCode: int } }
    this.values = {};
};

/** 
 * @param {number} key
 * @param {number} value
 * @param {number} duration time until expiration in ms
 * @return {boolean} if un-expired key already existed
 */
TimeLimitedCache.prototype.set = function (key, value, duration) {

    let keyExisted;

    // Clearing ongoing expiration timeout
    if (key in this.values) {
        clearTimeout(this.values[key].expireCode);
        keyExisted = true;

    } else {
        keyExisted = false;
    }

    // Updating/Creating new entry
    this.values[key] = {
        value,
        expireCode: setTimeout(() => {
            delete this.values[key];
        }, duration)
    }

    return keyExisted;

};

/** 
 * @param {number} key
 * @return {number} value associated with key
 */
TimeLimitedCache.prototype.get = function (key) {
    return ( key in this.values )
        ? this.values[key].value
        : -1;
};

/** 
 * @return {number} count of non-expired keys
 */
TimeLimitedCache.prototype.count = function () {
    return Object.keys(this.values).length;
};

/**
 * const timeLimitedCache = new TimeLimitedCache()
 * timeLimitedCache.set(1, 42, 1000); // false
 * timeLimitedCache.get(1) // 42
 * timeLimitedCache.count() // 1
 */