function groupObjectsByKey(array, key) {
    if (!Array.isArray(array)) {
        throw new Error("Invalid array");
    }

    const groupedObjects = {};

    for (const arrayElement of array) {
        if (isNonNullObject(arrayElement) && (key in arrayElement)) {
            groupObjectByKey(arrayElement, key, groupedObjects);
        }
    }
    return groupedObjects;
}

function groupObjectByKey(arrayElement, key, groupedObjects) {
    const keyValue = arrayElement[key];
    if (!groupedObjects[keyValue]) {
        groupedObjects[keyValue] = [];
    }
    groupedObjects[keyValue].push({...arrayElement});
}

function isNonNullObject(arrayElement) {
    return arrayElement && typeof arrayElement === 'object';
}

module.exports = {groupObjectsByKey};
