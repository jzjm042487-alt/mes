
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDMXEntity } from './dgmomglsympdmxentity';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLCKXXFd34Entity } from './dgmomglljjckglckxxfd34entity';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKQXXAf84Entity } from './dgmomglljjckglkqxxaf84entity';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMX119aEntity } from './dgmomglljjckglkcmx119aentity';
import { Modalcontainer2776dgmomglsympdwhAdministrativeInfo3facEntity } from './administrativeinfo3facentity';

@NgEntity({
    originalCode: "DGMOMGLSYMPD",
    nodeCode: "dgmomglsympds"
})
export class Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomTaskCode',
        dataField: 'momTaskCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTaskCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTaskCode: string;

    @NgField({
        originalDataField: 'MomDesignatedPeopleId',
        dataField: 'momDesignatedPeopleId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDesignatedPeopleId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momDesignatedPeopleId: string;

    @NgField({
        originalDataField: 'MomInventoryState',
        dataField: 'momInventoryState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventoryState',
    })
    momInventoryState: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomDesignatedPeopleName',
        dataField: 'momDesignatedPeopleName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDesignatedPeopleName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momDesignatedPeopleName: string;

    @NgList({
        dataField: 'dgmomglsympdmxs',
        originalDataField: '',
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDMXEntity

    })

    dgmomglsympdmxs: EntityList<Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDMXEntity>;
    @NgObject({
        dataField: 'momWareHouseId',
        originalDataField: 'MomWareHouseId',
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLCKXXFd34Entity
    })
    momWareHouseId: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLCKXXFd34Entity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKQXXAf84Entity
    })
    momReservoirArea: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKQXXAf84Entity;
    @NgObject({
        dataField: 'momInventoryDetailsId',
        originalDataField: 'MomInventoryDetailsId',
        type: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMX119aEntity
    })
    momInventoryDetailsId: Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMX119aEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2776dgmomglsympdwhAdministrativeInfo3facEntity
    })
    momCreateEdit: Modalcontainer2776dgmomglsympdwhAdministrativeInfo3facEntity;
}