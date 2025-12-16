const { groupObjectsByKey } = require('../../../main/resources/js/groupObjectsByKey');

describe('groupObjectsByKey', () => {
    const users = [
        { id: 1, name: 'bob' },
        { id: 2, name: 'sally' },
        { id: 3, name: 'bob', age: 30 },
        null,
        'string',
        { id: 4 } // no "name" key
    ];

    test('groups objects by "name"', () => {
        const result = groupObjectsByKey(users, 'name');
        expect(result).toEqual({
            bob: [
                { id: 1, name: 'bob' },
                { id: 3, name: 'bob', age: 30 }
            ],
            sally: [
                { id: 2, name: 'sally' }
            ]
        });
    });

    test('group objects by "age', () => {
        const result = groupObjectsByKey(users, 'age');
        expect(result).toEqual({
            30: [
                { id: 3, name: 'bob', age: 30 }
            ]
        });
    });

    test('ignore all objects if key is not present', () => {
        const result = groupObjectsByKey(users, 'noKey');
        expect(result).toEqual({

        });
    });

    test('ignores nulls, non-objects, and objects missing the key', () => {
        const result = groupObjectsByKey(users, 'name');
        expect(Object.keys(result)).toHaveLength(2);
        expect(result).not.toHaveProperty('id'); // object missing key is ignored
    });

    test('throws error if input is not an array', () => {
        expect(() => groupObjectsByKey(null, 'name')).toThrow('Invalid array');
        expect(() => groupObjectsByKey({}, 'name')).toThrow('Invalid array');
    });
});
